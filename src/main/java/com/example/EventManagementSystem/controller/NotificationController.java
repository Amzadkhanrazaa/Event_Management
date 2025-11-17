package com.example.EventManagementSystem.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    @PostMapping
    public String sendNotification(@RequestBody String message) {
        return "Notification sent: " + message;
    }
}