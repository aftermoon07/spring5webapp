package com.adityasuryawanshi.spring5webapp.controllers;

import org.springframework.ui.Model;
import com.adityasuryawanshi.spring5webapp.repositories.authorrepositories;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class authorcontroller {
    private authorrepositories authorrepositories;

    public authorcontroller(authorrepositories authorrepositories) {
        this.authorrepositories = authorrepositories;
    }
    @RequestMapping("/authors")
    public String getauthors(Model model){
        model.addAttribute("authors" ,authorrepositories.findAll() );
        return "authors";
    }

}
