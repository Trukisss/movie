package com.mycompany.movie.services;

//import java.util.List;

// paginacion y ordenamiento
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


import org.springframework.stereotype.Service;

import com.mycompany.movie.domain.Movie;
import com.mycompany.movie.repositories.MovieRepository;


// clase de servicios, se encarga de la logica de negocio, 
// es decir, de procesar los datos que se reciben de los controladores y de interactuar
// con los repositorios para obtener o guardar datos en la base de datos.
@Service
public class MovieServices {

    //Obejto de la clase MovieRepository, se encarga de interactuar con la base de datos
    private final MovieRepository movieRepository;

    //Constructor de la clase MovieServices, se encarga de inicializar el objeto movieRepository
    public MovieServices(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    // Metodo que se encarga de obtener todos los movies de la base de datos, utilizando el metodo findAll() del objeto movieRepository
    
    //Pageable es un objeto que se encarga de manejar la paginacion y el ordenamiento de los resultados,
    //  se utiliza para limitar la cantidad de resultados que se muestran en una pagina 
    // y para ordenar los resultados por un campo especifico
    public Page<Movie> findMovies(Pageable pageable) {
        //findAll() es un metodo que se encarga de obtener todos los movies de la base de datos, utilizando el metodo findAll() del objeto movieRepository
        //return movieRepository.findAll();

        //findMovies() es un metodo que se encarga de obtener todos los movies de la base de datos, 
        // utilizando el metodo findMovies() del objeto movieRepository
        return movieRepository.findByMovies(pageable);
    }

    // Busqueda por vendor
    public Page<Movie> findByVendorId(int vendorId, Pageable pageable) {
        return movieRepository.findByVendorId(vendorId, pageable);
    }

    // Busqueda por nombre de pelicula
    public Page<Movie> search(String query, Pageable pageable) {
        return movieRepository.search(query, pageable);
    }

    //Salvar nueva pelicula
    public void saveMovie(Movie movie) {
        movieRepository.save(movie);
    }


    
    public Movie findById(int id) {
        return movieRepository.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Movie not found"));
    }



    // Eliminar una pelicula por ID
    public void deleteById(int id) {
        movieRepository.deleteById(id);
    }
}
