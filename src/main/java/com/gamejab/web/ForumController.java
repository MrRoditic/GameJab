package com.gamejab.web;

import com.gamejab.dao.ForumDAO;
import com.gamejab.dao.GamesDAO;
import com.gamejab.model.Game;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.servlet.http.HttpSession;

@Controller
public class ForumController {
    private final ForumDAO forumDAO;
    private final GamesDAO gamesDAO;

    public ForumController(ForumDAO forumDAO, GamesDAO gamesDAO) {
        this.forumDAO = forumDAO;
        this.gamesDAO = gamesDAO;
    }

    @GetMapping("/forum")
    public String forumPage(@RequestParam(name = "gameId", required = false) Integer gameId,
                            Model model) throws Exception {
        model.addAttribute("posts", forumDAO.listPosts(gameId, 50, 5));
        model.addAttribute("gameId", gameId);
        
        if (gameId != null) {
            Game game = gamesDAO.getGameById(gameId);
            model.addAttribute("game", game);
        }
        
        return "forum";
    }

    @PostMapping("/forum")
    public String createPost(@RequestParam String title,
                             @RequestParam String content,
                             @RequestParam(name = "gameId", required = false) Integer gameId,
                             HttpSession session,
                             RedirectAttributes redirectAttributes) {
        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }

        try {
            if (title == null || title.trim().isEmpty() ||
                content == null || content.trim().isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Title and content are required.");
                return gameId != null ? "redirect:/forum?gameId=" + gameId : "redirect:/forum";
            }

            forumDAO.createPost(userId, gameId, title.trim(), content.trim());
            redirectAttributes.addFlashAttribute("success", "Post created successfully!");
            return gameId != null ? "redirect:/forum?gameId=" + gameId : "redirect:/forum";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to create post.");
            return gameId != null ? "redirect:/forum?gameId=" + gameId : "redirect:/forum";
        }
    }

    @PostMapping("/forum/reply")
    public String createReply(@RequestParam int postId,
                              @RequestParam String content,
                              @RequestParam(name = "gameId", required = false) Integer gameId,
                              HttpSession session,
                              RedirectAttributes redirectAttributes) {
        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }

        try {
            if (content == null || content.trim().isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Reply content is required.");
                return gameId != null ? "redirect:/forum?gameId=" + gameId : "redirect:/forum";
            }

            forumDAO.createReply(userId, postId, content.trim());
            redirectAttributes.addFlashAttribute("success", "Reply added!");
            return gameId != null ? "redirect:/forum?gameId=" + gameId : "redirect:/forum";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to add reply.");
            return gameId != null ? "redirect:/forum?gameId=" + gameId : "redirect:/forum";
        }
    }
}

