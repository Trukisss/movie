package com.mycompany.movie.controllers;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.mycompany.movie.domain.Movie;
import com.mycompany.movie.services.MovieServices;

import org.springframework.ui.Model;

@Controller
public class ListController {

    // Objeto de la clase MovieServices, se encarga de interactuar con la clase MovieServices para obtener los datos de las movies y mostrarlos en la vista
    private final MovieServices movieServices;
    
    // Constructor de la clase ListController, se encarga de inicializar el objeto movieServices
    public ListController(MovieServices movieServices) {
        this.movieServices = movieServices;
    }


    // Metodo que se encarga de mostrar la vista list.html, utilizando el metodo findMovies() 
    // del objeto movieServices para obtener los datos de las movies y mostrarlos en la vista
    @GetMapping("/")
    // El objeto Model se encarga de pasar los datos de las movies a la vista, utilizando el metodo addAttribute() 
    // para agregar un atributo llamado "movies" con el valor de la lista de movies obtenida del metodo 
    // findMovies() del objeto movieServices

    // Paginacion------
    // El parametro page se encarga de recibir el numero de pagina que se quiere mostrar, 
    // utilizando el parametro @RequestParam
    public String listMovies(Model model, @RequestParam(defaultValue = "0") int page){ 
        int pageSize = 4; // Cantidad de elementos por página
        //@RequestParam se encarga de recibir el numero de pagina que se quiere mostrar, 
        // utilizando el parametro page
        Page<Movie> moviePage = movieServices.findMovies(PageRequest.of(page, pageSize));
        model.addAttribute("movies", moviePage.getContent()); // Agrega la lista de movies a la vista
        model.addAttribute("currentPage", page); // Agrega la página actual a la vista
        model.addAttribute("totalPages", moviePage.getTotalPages()); // Agrega el total de páginas a la vista
        model.addAttribute("vendorId", null); // No hay vendor seleccionado, por lo que se establece como null
        return "list";
    }

        // Metodo que se encarga de mostrar la vista list.html, utilizando el metodo findByVendorId()

    @GetMapping("/movieByVendor")
    public String ListMoviesByVendor(Model model, @RequestParam int vendorId, @RequestParam(defaultValue = "0") int page){
        int pageSize = 4;
        Page<Movie> moviePage = movieServices.findByVendorId(vendorId, PageRequest.of(page, pageSize));
        model.addAttribute("movies", moviePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", moviePage.getTotalPages());
        model.addAttribute("vendorId", vendorId);
        return "list";
    } 

    //Metodo de busqueda por nombre de pelicula
    @GetMapping("/search")
    public String search(Model model, @RequestParam("q") String query, @RequestParam(defaultValue = "0") int page) {
        int pageSize = 4;
        Page<Movie> moviePage = movieServices.search(query, PageRequest.of(page, pageSize));
        model.addAttribute("movies", moviePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", moviePage.getTotalPages());
        model.addAttribute("query", query);
        return "list";
    }


    // Mostrar una pelicula por su id
    @GetMapping("/moviesDetails/{id}")
    public String viewMovieDetails(@PathVariable Integer id, Model model){
        Movie movie = movieServices.findById(id);
        model.addAttribute("movie", movie);
        return "movie-details";
    }
}
