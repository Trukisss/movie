package com.mycompany.movie.repositories;

// import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

// paginacion y ordenamiento
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


import com.mycompany.movie.domain.Movie;

public interface MovieRepository  extends JpaRepository<Movie, Integer> {


    // Crear metodo para mostrar peliculas en orden alfabetico, utilizando el nombre de la pelicula
    @Query("SELECT m FROM Movie m ORDER BY m.name ASC")
    Page<Movie> findByMovies(Pageable pageable);


    //metodo para filtrar por vendor, utilizando id del vendor
    @Query("SELECT m FROM Movie m WHERE m.vendor.id = ?1 order by m.name ASC")
    Page<Movie> findByVendorId(int vendorId, Pageable pageable);


    //Metodo para hacer un buscador
    @Query("SELECT m FROM Movie m where m.name like %?1%")
    Page<Movie> search(String query, Pageable pageable);
    
}
