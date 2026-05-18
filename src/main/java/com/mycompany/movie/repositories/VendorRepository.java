package com.mycompany.movie.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.mycompany.movie.domain.Vendor;

public interface VendorRepository extends JpaRepository<Vendor, Integer> {
    
    @Query("SELECT v FROM Vendor v ORDER BY v.name ASC")
    List<Vendor> findAll();

}
