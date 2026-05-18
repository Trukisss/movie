package com.mycompany.movie.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mycompany.movie.domain.Role;

public interface RoleRepository extends JpaRepository<Role, Integer> {



    public Role findByName(String name);
}
