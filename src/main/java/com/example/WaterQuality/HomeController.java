package com.example.WaterQuality;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/awareness")
    public String awareness() {
        return "awareness";
    }

    @GetMapping("/report")
    public String report() {
        return "report";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }
}