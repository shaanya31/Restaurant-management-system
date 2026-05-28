package com.stayease.stayease.controller;

import com.stayease.stayease.service.GroqService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AIController {

    @Autowired
    private GroqService groqService;

    @GetMapping("/ai-room")
    public String aiPage() {
        return "ai-room";
    }

    @PostMapping("/generate-description")
    public String generateDescription(
            @RequestParam String roomType,
            Model model
    ) {

        String response =
                groqService.generateDescription(roomType);

        model.addAttribute("description", response);

        return "ai-room";
    }
}