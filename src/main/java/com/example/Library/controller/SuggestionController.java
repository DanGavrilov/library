package com.example.Library.controller;

import com.example.Library.model.Suggestion;
import com.example.Library.model.User;
import com.example.Library.service.SuggestionService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class SuggestionController {
    private final SuggestionService suggestionService;

    public SuggestionController(SuggestionService suggestionService){
        this.suggestionService = suggestionService;
    }

    @PostMapping("/suggestions")
    public String sendSuggestion(@RequestParam String text, @RequestParam User user){

        suggestionService.addSuggestion(text, user);
        return "redirect:/suggestions";

    }
}
