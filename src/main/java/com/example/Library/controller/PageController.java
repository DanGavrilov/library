package com.example.Library.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/suggestions")
    public String suggestionsPage(){
        return "suggestions";
    }

    @GetMapping("/")
    public String homePage(){
        return "main";
    }

    @GetMapping("/register")
    public String registerPage(){
        return "register";
    }

    @GetMapping("/login")
    public String loginPage(){
        return "login";
    }

    @GetMapping("/books")
    public String booksPage(){
        return "books";
    }
}
