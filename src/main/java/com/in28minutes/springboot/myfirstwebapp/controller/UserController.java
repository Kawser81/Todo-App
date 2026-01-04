package com.in28minutes.springboot.myfirstwebapp.controller;

import com.in28minutes.springboot.myfirstwebapp.domain.Login;
import com.in28minutes.springboot.myfirstwebapp.model.LoginInfo;
import com.in28minutes.springboot.myfirstwebapp.service.LoginService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserController {
    @Autowired
    private LoginService loginService;

    @GetMapping("/")
    public String home(HttpSession session) {
        if (session.getAttribute("userId") != null) {
            return "redirect:/notes";
        }
        return "redirect:/signup";
    }

    @GetMapping("/signup")
    public String showSignup(Model model) {
        model.addAttribute("loginInfo", new LoginInfo());
        return "signup";
    }

    @PostMapping("/signup")
    public String signup(@ModelAttribute LoginInfo loginInfo, HttpSession session, Model model) {
        try {
            loginService.signup(loginInfo);
            return "redirect:/login";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "signup";
        }
    }

    @GetMapping("/login")
    public String showLogin(Model model) {
        model.addAttribute("loginInfo", new LoginInfo());
        return "login";
    }

    @PostMapping("/login")
    public String login(@ModelAttribute LoginInfo loginInfo, HttpSession session, Model model) {
        try {
            Login user = loginService.login(loginInfo);
            session.setAttribute("userId", user.getId());
            session.setAttribute("username", user.getUsername());
            return "redirect:/notes";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "login";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}