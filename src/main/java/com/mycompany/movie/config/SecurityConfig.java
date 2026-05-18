package com.mycompany.movie.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
//esta anotación habilita la seguridad web en la aplicación, 
// lo que permite configurar aspectos relacionados con la autenticación y autorización de usuarios.
@EnableWebSecurity
public class SecurityConfig {

        // SecurityFilterChain es una interfaz que define la cadena de filtros de 
        // seguridad que se aplicarán a las solicitudes HTTP entrantes.
        // El método securityFilterChain() se anota con @Bean, lo que indica que
        // Spring debe gestionar esta configuración como un bean en el contexto de la aplicación.
        @Bean
        //HttpSecurity es una clase que proporciona una forma de configurar la seguridad web para la aplicación.
        public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
            return http
            //authorizeHttpRequests se utiliza para configurar las reglas de autorización para las solicitudes HTTP entrantes.
            .authorizeHttpRequests(auth -> auth // auth es un objeto que representa la configuración de autorización.
               // Rutas públicas
                 .requestMatchers("/*", "/moviesDetails/*", "/movieByVendor/**", 
                 "/search/**", "/css/**", "/js/**", "/img/**", "/images/**",
                  "/login", "/logout").permitAll()
 
                 
                 // Rutas que requieren autenticación
              
                 .requestMatchers("/movies/edit/**").hasAnyRole("ADMIN", "EDITOR")
                 .requestMatchers("/movies/update").hasAnyRole("ADMIN","EDITOR")    
                 .requestMatchers("/movies/delete/**").hasRole("ADMIN")
                 .requestMatchers("/admin/**").hasRole("ADMIN")
                 .requestMatchers("/genres/**").hasRole("ADMIN")
            )
            //formLogin se utiliza para configurar la autenticación basada en formularios, 
            // lo que permite a los usuarios iniciar sesión a través de una página
            //  de inicio de sesión personalizada.
            .formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/", true))
            .logout(config -> config.logoutSuccessUrl("/"))
            .build();
            
        } 


        @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


}
