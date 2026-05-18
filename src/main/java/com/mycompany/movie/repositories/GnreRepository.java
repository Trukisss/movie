package com.mycompany.movie.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import com.mycompany.movie.domain.Genre;

public interface GnreRepository extends JpaRepository<Genre, Integer> 
{

}
