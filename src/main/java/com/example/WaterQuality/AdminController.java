package com.example.WaterQuality;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@CrossOrigin
public class AdminController {

    @GetMapping("/admin-dashboard")
    public String adminDashboard() {
        return "admin-dashboard";
    }
    @GetMapping("/view-reports")
public String viewReports() {
    return "view-reports";
}
@GetMapping("/admin-login")
public String adminLogin() {
    return "admin-login";
}
@GetMapping("/manage-reports")
public String manageReports() {
    return "view-reports";
}

    @PostMapping("/api/admin/login")
    @ResponseBody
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