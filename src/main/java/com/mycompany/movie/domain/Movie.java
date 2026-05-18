package com.mycompany.movie.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotBlank(message = "Name cannot be empty")
    private String name;
    @NotBlank(message = "Description cannot be empty")
    private String description;
    
    private String img; 

    //Agregamos la relacion con la nueva columna de Genero 
    // Una pelicula tiene un solo genero, pero un genero puede tener varias peliculas
    
    // @JoinColumn se utiliza para especificar la columna de la base de datos que se utilizará para
    //  unir la entidad Movie con la entidad Genre, en este caso, se llama "genre_id".
    @ManyToOne
    @JoinColumn(name = "genre_id") 
    private Genre genre;


 
    //Relacionamos con Vendor, una pelicula tiene un solo vendor, pero un vendor puede tener varias peliculas
    @ManyToOne
    private Vendor vendor;

    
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
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public String getImg() {
        return img;
    }
    public void setImg(String img) {
        this.img = img;
    }
    public Vendor getVendor() {
        return vendor;
    }
    public void setVendor(Vendor vendor) {
        this.vendor = vendor;
    }
       public Genre getGenre() {
        return genre;
    }
    public void setGenre(Genre genre) {
        this.genre = genre;
    }
   

    



    
}
