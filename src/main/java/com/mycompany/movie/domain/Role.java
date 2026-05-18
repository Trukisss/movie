package com.mycompany.movie.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
// esta notacion indica que esta clase es una entidad de JPA, 
// lo que significa que se mapeará a una tabla en la base de datos
@Table(name = "roles")
// esta notacion especifica el nombre de la tabla en la base de datos a la que se mapeará esta entidad, 
// en este caso, la tabla se llamará "roles"
public class Role {

    @Id                         
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // esta notacion indica que el campo "name" no puede ser nulo y debe ser único en la base de datos,
    // lo que significa que no puede haber dos roles con el mismo nombre en la base de
    @Column(nullable = false, unique = true)
    private String name;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    

}