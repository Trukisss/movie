package com.mycompany.movie.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mycompany.movie.domain.AppUser;

public interface AppUserRepository  extends JpaRepository<AppUser, Integer> {


    public AppUser findByEmail(String email);

}
