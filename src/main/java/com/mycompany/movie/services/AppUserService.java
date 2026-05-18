package com.mycompany.movie.services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.mycompany.movie.domain.AppUser;
import com.mycompany.movie.repositories.AppUserRepository;

//UserDetailsService es una interfaz de Spring Security 
// que se utiliza para cargar los detalles de un usuario
//  a partir de su nombre de usuario (en este caso, el email).
@Service
public class AppUserService implements UserDetailsService {

    @Autowired
    private AppUserRepository appUserRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        AppUser appUser = appUserRepository.findByEmail(email);
        if (appUser != null) {
            String role = appUser.getRole().getName().replace("ROLE_", ""); // Eliminar el prefijo "ROLE_" del nombre del rol
            var springUser = User.withUsername(appUser.getFirstName()) // Utilizar 
            // el nombre del usuario como username en Spring Security
            .password(appUser.getPassword()) // Utilizar la contraseña del usuario para la autenticación
            .roles(role) // Asignar el rol del usuario para la autorización
            .build(); // Construir un objeto UserDetails utilizando el builder de Spring Security,
             // que se utilizará para la autenticación y autorización en Spring Security

            return springUser;
        }
        throw new UsernameNotFoundException("User not found with email: " + email);
    }

  
}
