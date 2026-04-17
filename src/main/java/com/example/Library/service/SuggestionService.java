package com.example.Library.service;


import com.example.Library.model.Suggestion;
import com.example.Library.model.User;
import com.example.Library.repository.SuggestionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SuggestionService {

    private final SuggestionRepository suggestionRepository;

    public SuggestionService(SuggestionRepository suggestionRepository){
        this.suggestionRepository = suggestionRepository;
    }

    public List<Suggestion> getAllSuggestions(){
        return suggestionRepository.findAll();
    }

    public void saveSuggestion(Suggestion suggestion){
        suggestionRepository.save(suggestion);
    }

    public void addSuggestion(String text, User current_user){
        Suggestion suggestion = new Suggestion();
        suggestion.setText(text);
        suggestion.setUser(current_user);
        saveSuggestion(suggestion);


    }

}
