package com.taskline.taskline.controller;

import com.taskline.taskline.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String id,
            @RequestParam String password,
            HttpSession session) {

        boolean result = userService.login(id, password);

        if (result) {
            session.setAttribute("loginId", id);
//            return "로그인 성공"
            return "redirect:/index";
        }
        return "redirect:/login?error=1";
    }

    @PostMapping("/signup")
    public String signup(
            @RequestParam String loginId,
            @RequestParam String password,
            @RequestParam String email,
            @RequestParam String name) {

        boolean result = userService.signup(loginId, password, email, name);

        if(result){ return "redirect:/login"; }

        return "redirect:/signup?error=duplicate";
    }
}