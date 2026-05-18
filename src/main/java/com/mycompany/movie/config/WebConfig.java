package com.mycompany.movie.config;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;


//Esta clase se encarga de configurar la ruta para acceder a las imagenes subidas, 
// utilizando el metodo addResourceHandlers() para mapear la ruta /images/** 
// a la carpeta src/main/resources/static/images/ donde se almacenan las imagenes subidas
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Mapear la ruta /images/** a la carpeta /images/
        registry.addResourceHandler("/images/**")
                .addResourceLocations("file:images/");
    }

}
