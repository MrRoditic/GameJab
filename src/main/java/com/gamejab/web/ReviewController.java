package com.gamejab.web;

import com.gamejab.dao.GamesDAO;
import com.gamejab.dao.ReviewsDAO;
import com.gamejab.model.Game;
import com.gamejab.model.ReviewView;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.servlet.http.HttpSession;

@Controller
public class ReviewController {
    private final ReviewsDAO reviewsDAO;
    private final GamesDAO gamesDAO;

    public ReviewController(ReviewsDAO reviewsDAO, GamesDAO gamesDAO) {
        this.reviewsDAO = reviewsDAO;
        this.gamesDAO = gamesDAO;
    }

    @GetMapping("/review")
    public String reviewPage(@RequestParam(name = "gameId") Integer gameId,
                             HttpSession session,
                             Model model) throws Exception {
        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }

        if (gameId == null) {
            return "redirect:/";
        }

        Game game = gamesDAO.getGameById(gameId);
        if (game == null) {
            return "redirect:/";
        }

        model.addAttribute("game", game);
        
        // Check for existing review
        ReviewView existingReview = reviewsDAO.getMyReviewForGame(userId, gameId);
        model.addAttribute("existingReview", existingReview);
        
        return "review";
    }

    @PostMapping("/review")
    public String submitReview(@RequestParam(name = "gameId") int gameId,
                               @RequestParam int rating,
                               @RequestParam String reviewText,
                               HttpSession session,
                               RedirectAttributes redirectAttributes) {
        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }

        try {
            if (rating < 1 || rating > 5) {
                redirectAttributes.addFlashAttribute("error", "Rating must be between 1 and 5.");
                return "redirect:/review?gameId=" + gameId;
            }

            if (reviewText == null || reviewText.trim().isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Review text is required.");
                return "redirect:/review?gameId=" + gameId;
            }

            reviewsDAO.upsertReview(userId, gameId, rating, reviewText.trim());
            return "redirect:/game?id=" + gameId + "&msg=Review saved!";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to save review.");
            return "redirect:/review?gameId=" + gameId;
        }
    }
}

