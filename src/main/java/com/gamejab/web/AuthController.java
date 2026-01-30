package com.gamejab.web;

import com.gamejab.dao.UsersDAO;
import com.gamejab.model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.servlet.http.HttpSession;

@Controller
public class AuthController {
    private final UsersDAO usersDAO;

    public AuthController(UsersDAO usersDAO) {
        this.usersDAO = usersDAO;
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String loginSubmit(@RequestParam String identifier,
                              @RequestParam String password,
                              HttpSession session,
                              RedirectAttributes redirectAttributes) {
        try {
            User user = usersDAO.loginByUsernameOrEmail(identifier, password);
            if (user == null) {
                redirectAttributes.addFlashAttribute("error", "Invalid username/email or password.");
                return "redirect:/login";
            }
            session.setAttribute("userId", user.getId());
            session.setAttribute("username", user.getUsername());
            return "redirect:/?msg=Welcome back, " + user.getUsername() + "!";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Login failed. Please try again.");
            return "redirect:/login";
        }
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String registerSubmit(@RequestParam String username,
                                  @RequestParam String email,
                                  @RequestParam String password,
                                  RedirectAttributes redirectAttributes) {
        try {
            if (username == null || username.trim().isEmpty() ||
                email == null || email.trim().isEmpty() ||
                password == null || password.trim().isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "All fields are required.");
                return "redirect:/register";
            }
            
            usersDAO.createUser(username.trim(), email.trim(), password);
            return "redirect:/login?msg=Account created! Please log in.";
        } catch (Exception e) {
            String msg = "Registration failed.";
            if (e.getMessage() != null && e.getMessage().contains("Duplicate")) {
                msg = "Username or email already exists.";
            }
            redirectAttributes.addFlashAttribute("error", msg);
            return "redirect:/register";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/?msg=You have been logged out.";
    }

    @GetMapping("/profile")
    public String profile(HttpSession session, Model model) {
        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }
        
        try {
            User user = usersDAO.getById(userId);
            if (user == null) {
                session.invalidate();
                return "redirect:/login";
            }
            model.addAttribute("user", user);
            return "profile";
        } catch (Exception e) {
            return "redirect:/login";
        }
    }
}


