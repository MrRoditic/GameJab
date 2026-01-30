package com.gamejab.web;

import com.gamejab.dao.GamesDAO;
import com.gamejab.dao.ReviewsDAO;
import com.gamejab.dao.ForumDAO;
import com.gamejab.model.Game;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {
    private final GamesDAO gamesDAO;
    private final ReviewsDAO reviewsDAO;
    private final ForumDAO forumDAO;

    public HomeController(GamesDAO gamesDAO, ReviewsDAO reviewsDAO, ForumDAO forumDAO) {
        this.gamesDAO = gamesDAO;
        this.reviewsDAO = reviewsDAO;
        this.forumDAO = forumDAO;
    }

    @GetMapping("/")
    public String index(Model model) throws Exception {
        model.addAttribute("games", gamesDAO.listGames());
        return "index";
    }

    @GetMapping("/game")
    public String game(@RequestParam(name = "id", required = false) Integer id, 
                       Model model, 
                       HttpSession session) throws Exception {
        if (id == null) {
            return "redirect:/";
        }
        
        Game game = gamesDAO.getGameById(id);
        model.addAttribute("game", game);
        
        if (game != null) {
            model.addAttribute("reviews", reviewsDAO.listReviewsForGame(id));
            model.addAttribute("forumPosts", forumDAO.listPosts(id, 3, 2));
            
            // Check if user has already reviewed
            Integer userId = (Integer) session.getAttribute("userId");
            if (userId != null) {
                model.addAttribute("myReview", reviewsDAO.getMyReviewForGame(userId, id));
            }
        }
        
        return "game";
    }
}

