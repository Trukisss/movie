package com.mycompany.movie.controllers;

import com.mycompany.movie.domain.Genre;
import com.mycompany.movie.services.GenreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class GenreController {

    @Autowired
    private GenreService genreService;

    @GetMapping("/genres/list")
    public String listGenres(Model model){
        model.addAttribute("genres", genreService.findGenres());
        return "genres/list";
    }

    @GetMapping("/genres/add")
    public String saveGenre(Model model){
        model.addAttribute("genre", new Genre());
        return "genres/add";
    }


    @PostMapping("genres/add")
    public String saveGenre(@ModelAttribute Genre genre, RedirectAttributes redirectAttributes){
        genreService.save(genre);
        redirectAttributes.addFlashAttribute("message", "Genre added successfully");
        return "redirect:/genres/list";
    }

    
    @GetMapping("/genres/edit/{id}")
    public String showEditGenreForm(@PathVariable Integer id, Model model){
        Genre genre = genreService.findById(id).orElse(null);
        model.addAttribute("genre", genre);
        return "genres/edit";
    }


    @PostMapping("/genres/edit/{id}")
    public String editGenre(@PathVariable Integer id, @ModelAttribute Genre genre, RedirectAttributes redirectAttributes){
        genre.setId(id);
        genreService.save(genre);
        redirectAttributes.addFlashAttribute("message", "Genre updated successfully");
        return "redirect:/genres/list";
       
    }

    @PostMapping("/genres/delete/{id}")
    public String deleteGenre(@PathVariable Integer id, RedirectAttributes redirectAttributes){ 
        genreService.deleteById(id);
        redirectAttributes.addFlashAttribute("message", "Genre deleted successfully");
        return "redirect:/genres/list";
    }



}
