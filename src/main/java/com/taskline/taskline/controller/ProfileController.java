package com.taskline.taskline.controller;

import com.taskline.taskline.entity.User;
import com.taskline.taskline.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProfileController {

    private final UserRepository userRepository;

    public ProfileController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/profile")
    public String profile(
            HttpSession session,
            Model model) {
        String loginId = (String) session.getAttribute("loginId");

        if(loginId == null){ return "redirect:/login"; }

        User user = userRepository.findByLoginId(loginId);

        if(user==null) { return "redirect:/login"; }

        model.addAttribute("user", user);

        return "profile";
    }

}