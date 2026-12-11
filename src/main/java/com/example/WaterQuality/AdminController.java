package com.example.WaterQuality;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin
public class AdminController {

    @PostMapping("/login")
    public String login(@RequestBody AdminLogin admin) {

        if ("admin".equals(admin.getUsername())
                && "admin123".equals(admin.getPassword())) {

            return "Login Successful";
        }

        return "Invalid Username or Password";
    }
}

class AdminLogin {

    private String username;
    private String password;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}