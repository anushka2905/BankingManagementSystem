package com.example.paul.controllers;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {

    // ✅ Root page - shows index.html
    @GetMapping("/")
    public String home() {
        return "index"; // templates/index.html
    }

    // ✅ Explicit login mapping - no more ambiguity
    @GetMapping("/login")
    public String showLoginPage() {
        return "login"; // templates/login.html
    }

    @GetMapping("/register")
    public String register() {
        return "register"; // templates/register.html
    }

    @GetMapping("/user-dashboard")
    public String userDashboard() {
        return "user-dashboard"; // templates/user-dashboard.html
    }

    @GetMapping("/admin-dashboard")
    public String adminDashboard() {
        return "admin-dashboard"; // templates/admin-dashboard.html
    }

    @GetMapping("/transaction")
    public String transaction() {
        return "transaction"; // templates/transaction.html
    }

    @GetMapping("/history")
    public String history() {
        return "history"; // templates/history.html
    }

    // ✅ Redirect users based on role after login
    @GetMapping("/post-login")
    public String postLogin(Authentication authentication) {
        if (authentication != null && authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
            return "redirect:/admin-dashboard";
        } else {
            return "redirect:/user-dashboard";
        }
    }
    @GetMapping("/book-slot")
    public String bookSlotPage() {
        return "book-slot";
    }

    @GetMapping("/my-bookings")
    public String myBookingsPage() {
        return "my-bookings";
    }

    @GetMapping("/admin-slots")
    public String adminSlotsPage() {
        return "admin-slots";
    }

    @GetMapping("/admin-view-bookings")
    public String adminBookings() {
        return "admin-view-bookings"; // Thymeleaf template
    }

}
