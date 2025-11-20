package com.nurturejoy.NurtureJoy;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;

@Controller
public class HomeController {

    // Patient dashboard
    @GetMapping("/home")
    public String home(Model model, Principal principal) {
        // principal.getName() returns the logged-in username
        if (principal != null) {
            model.addAttribute("username", principal.getName());
        }
        // later we can add week number, alerts, etc.
        return "home"; // templates/home.html
    }

    // Optional: if someone hits "/", redirect to /home when logged in
    @GetMapping("/")
    public String root(Model model, Principal principal) {
        if (principal != null) {
            return "redirect:/home";
        }
        // not logged in → could show a simple landing or redirect to login
        return "redirect:/login";
    }
}
