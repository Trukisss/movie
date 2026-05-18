package com.mycompany.movie.controllers;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.mycompany.movie.domain.AppUser;
import com.mycompany.movie.domain.RegisterDto;
import com.mycompany.movie.domain.Role;
import com.mycompany.movie.repositories.AppUserRepository;
import com.mycompany.movie.repositories.RoleRepository;
import org.springframework.validation.FieldError;

import jakarta.validation.Valid;

@Controller
public class AccountController {

    @Autowired
    private AppUserRepository repo;

    @Autowired
    private RoleRepository roleRepo;

    @Autowired
    // BCryptPasswordEncoder es una clase de Spring Security que se utiliza para
    // cifrar contraseñas de forma segura,
    // lo que ayuda a proteger las contraseñas de los usuarios en caso de que la
    // base de datos sea comprometida.
    private PasswordEncoder passwordEncoder;

    @GetMapping("/register")
    public String register(Model model){
    RegisterDto registerDto = new RegisterDto();
    //Añade el objeto registerDto al modelo para que esté disponible en la vista "register".
    model.addAttribute(registerDto);
    // añade un atributo success con valor false para indicar que aún no se ha registrado nada.
    model.addAttribute("success", false);
    return "register";
    }

    @PostMapping("/register")
    //@ModelAttribute se utiliza para vincular los datos del formulario enviados por el cliente con un objeto Java, en este caso, un objeto de tipo RegisterDto.
    public String register(@Valid @ModelAttribute RegisterDto registerDto, BindingResult result, Model model){
       
        // este if verifica si hay errores de validación en el objeto registerDto, 
        // que se ha anotado con @Valid para habilitar la validación automática.
        if (result.hasErrors()) {
            return "register";
        }

        if (!registerDto.getPassword().equals(registerDto.getConfirmPassword())) {
            result.addError(new FieldError("registerDto", "confirmPassword", "Passwords do not match"));
            return "register";
        }

       try{
        //Obetener el Rol del usuario
        Role role = roleRepo.findByName("ROLE_USER");
        if (role == null) {
            throw new RuntimeException("Role not found: ROLE_USER");
        }
        
        AppUser newuser = new AppUser();
        newuser.setFirstName(registerDto.getFirstName());
        newuser.setLastName(registerDto.getLastName());
        newuser.setEmail(registerDto.getEmail());
        newuser.setPhone(registerDto.getPhone());
        newuser.setAddress(registerDto.getAddress());
        newuser.setRole(role);
        newuser.setCreatedAt(new Date());

        //codifcar la contraseña del usuairo 
        newuser.setPassword(passwordEncoder.encode(registerDto.getPassword()));


        // Guardar el nuevo usuario en la base de datos utilizando el repositorio de usuarios
        repo.save(newuser);

        //Limpiar el formulario despues de guardar el usuario
        model.addAttribute("registerDto", new RegisterDto());
        model.addAttribute("success", true); // Agregar un atributo para indicar que el registro fue exitoso
        
    }catch(Exception e){
        //manejar la excepcion y mostrar un mensaje de error en el formulario
        result.addError(new FieldError("registerDto", "firstName", e.getMessage()));
        
       }
       return "register";
    }
}
