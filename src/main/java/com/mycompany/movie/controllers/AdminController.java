package com.mycompany.movie.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.mycompany.movie.domain.AppUser;
import com.mycompany.movie.domain.Role;
import com.mycompany.movie.repositories.AppUserRepository;
import com.mycompany.movie.repositories.RoleRepository;

import java.util.List;

@Controller
public class AdminController {




    @Autowired
    private AppUserRepository appUserRepository;

    @Autowired
    private RoleRepository roleRepository;



    @GetMapping("/admin/dashboard")
    public String dashboard(Model model){
        List<AppUser> users = appUserRepository.findAll();
        List<Role> roles = roleRepository.findAll();
        model.addAttribute("users", users);
        model.addAttribute("roles", roles);
        return "admin/dashboard";
    }



    //actualizar el rol dee¿l usuario
    @PostMapping("/admin/updateRole")
    public String updateRole(@RequestParam("userId") Integer userId, @RequestParam("roleId") Integer roleId,
     RedirectAttributes redirectAttributes){
        AppUser user = appUserRepository.findById(userId).orElse(null);
        Role role = roleRepository.findById(roleId).orElse(null);
        if(user != null && role != null){
            user.setRole(role);
            appUserRepository.save(user);
            redirectAttributes.addFlashAttribute("message", "Role updated successfully");
        } else {
            redirectAttributes.addFlashAttribute("error", "User or Role not found");
        }
        return "redirect:/admin/dashboard";
    }


    //Elimiar un usuario
    @PostMapping("/admin/deleteUser")
    public String deleteUser(@RequestParam("userId") Integer userId, RedirectAttributes redirectAttributes){
        AppUser user = appUserRepository.findById(userId).orElse(null);
        if(user != null){
            appUserRepository.delete(user);
            redirectAttributes.addFlashAttribute("message", "User deleted successfully");
        } else {
            redirectAttributes.addFlashAttribute("error", "User not found");
        }
        return "redirect:/admin/dashboard";
    }
}
