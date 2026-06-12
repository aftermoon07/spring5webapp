package com.adityasuryawanshi.spring5webapp.controllers;
import com.adityasuryawanshi.spring5webapp.repositories.bookrepositories;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller

public class bookcontroller {
    private bookrepositories bookrepositories;
    public bookcontroller(bookrepositories bookrepositories) {
        this.bookrepositories = bookrepositories;
    }
   @RequestMapping("/books")
    public String getbooks(Model model){
    model.addAttribute("books",bookrepositories.findAll());
    return "books";
    }
}
