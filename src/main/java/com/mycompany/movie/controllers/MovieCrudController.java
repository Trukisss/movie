package com.mycompany.movie.controllers;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.mycompany.movie.domain.Movie;
import com.mycompany.movie.services.MovieServices;
import com.mycompany.movie.services.VendorServices;
import com.mycompany.movie.services.GenreService;

import jakarta.validation.Valid;

import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;



//liberias necesarias para la subida de imagenes
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.io.IOException;


@Controller
public class MovieCrudController {

    //inicializar el controlador de movies, se encarga de manejar las peticiones relacionadas con las movies,
    //  como mostrar el formulario para crear una nueva movie o mostrar la lista de movies
    private final MovieServices movieServices;
    private final VendorServices vendorServices;
    private final GenreService genreService;


    public MovieCrudController(MovieServices movieServices, VendorServices vendorServices, GenreService genreService) {
        this.movieServices = movieServices;
        this.vendorServices = vendorServices;
        this.genreService = genreService;
    }

    @GetMapping("/movies/new")
    public String newMovie(Model model){
        model.addAttribute("vendors", vendorServices.findVendors());
        //new Movie() es un objeto de la clase Movie, se encarga de crear una nueva movie vacia para mostrarla en el formulario,
        model.addAttribute("movie", new Movie());

        model.addAttribute("genres", genreService.findGenres());
        return "formMovie";
    }

    

    //getMapping para mostrar el formulario de edicion de una movie,
    //  utilizando el metodo findById() del objeto movieServices para obtener la movie a editar y 
    // mostrarla en el formulario
    @GetMapping("/movies/edit/{id}")
    public String showEditionForm(@PathVariable("id") Integer id, Model model){

        //Buscar la peli por ID
        Movie movie = movieServices.findById(id);

        // si la peli no existe, lanzar una excepcion
        if(movie == null){
            throw new IllegalArgumentException("Invalid movie Id:" + id);
        }
        // reutilizar el mismo formulario para crear una nueva movie y editar una movie existente, 
        // utilizando el mismo objeto "movie" para mostrar los datos de la movie a editar en el formulario
        // Agregar la lista de vendors al modelo para mostrarla en el formulario, 
        // utilizando el metodo findVendors() del objeto vendorServices
        model.addAttribute("vendors", vendorServices.findVendors());
        model.addAttribute("movie", movie);
        model.addAttribute("genres", genreService.findGenres());
        return "formMovie";
    }



    @PostMapping("/movies/delete/{id}")
    public String deleteMovie(@PathVariable("id") Integer id) {

        //Obetine la pelicula para verificar si esta tiene img asocida

        Movie movie = movieServices.findById(id);


        if(movie != null && movie.getImg() != null){
            //Definir la ruta de la imagen a eliminar
            String imagePath = "images/" + movie.getImg();
            try {
                //inteta elimiar la img del sistema de archivos
                Path path = Paths.get(imagePath);
                Files.deleteIfExists(path);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        movieServices.deleteById(id);
        return "redirect:/";
    }
    
    // Metodo que es usado por el formulario para guardar una nueva movie o editar una movie existente

    @PostMapping("/movies/save")
        public String saveMovie(@Valid Movie movie,
             BindingResult result, 
             @RequestParam("imageFile") MultipartFile imageFile, // se encarga de manejar
             //  la subida de imagenes, utilizando el objeto MultipartFile para recibir el archivo de imagen enviado desde el formulario
            Model model, RedirectAttributes 
        redirectAttributes
        ){
            if(result.hasErrors()){
                // Si hay errores de validacion, mostrar el formulario nuevamente con los errores,
                // utilizando el objeto BindingResult para mostrar los errores en la vista
                model.addAttribute("vendors", vendorServices.findVendors());
                model.addAttribute("genres", genreService.findGenres());
                redirectAttributes.addFlashAttribute("errorMessage", "Please correct the errors in the form!");
                return "formMovie";
            }

            //Verificar si el campo de imagen no esta vacio antes de procesarlo 
            if(!imageFile.isEmpty()){
                // crear un nombre unico para la imagen usando el titulo de la pelicula 
                // y una marca de tiempo
                String titleFormatted = movie.getName().replaceAll("[^a-zA-Z0-9]", "_");
                String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
                String extension = imageFile.getOriginalFilename() != null ? 
                imageFile.getOriginalFilename().substring(imageFile.getOriginalFilename().lastIndexOf('.')) 
                : ""; // Obtener la extensión del archivo de imagen

                String nuevoNombreArchivo = titleFormatted + "_" + timestamp + extension; // nombre final del archivo de imagen



                // Definir la ruta donde se guardará la imagen
                String rutaImagenes = "images/";

                // Crea la ruta completa para guardar la imagen
                Path rutaCompleta = Paths.get(rutaImagenes + nuevoNombreArchivo);

                try {
                    // Guardar la imagen en el sistema de archivos
                    Files.write(rutaCompleta, imageFile.getBytes());
                    

                    // Asigna la url a la entidad Movie,
                    //  se guarda el nombre del archivo en la base de datos, 
                    // para luego mostrar la imagen en la vista
                    movie.setImg(nuevoNombreArchivo); 

                } catch (IOException e) {
                    e.printStackTrace();
                    redirectAttributes.addFlashAttribute("errorMessage", "Failed to upload image!");
                    return "formMovie";
                }   
            }




            // mensaje de exito 
            String successMessage = (movie.getId() == null) ? "Movie created successfully!" : "Movie updated successfully!";
            movieServices.saveMovie(movie);
            redirectAttributes.addFlashAttribute("successMessage", successMessage);
            return "redirect:/moviesDetails/" + movie.getId();
        }



        // postMapping para editar 
        @PostMapping("/movies/update")
        public String updateMovie(@Valid Movie movie, 
            BindingResult result,
            @RequestParam(value = "imageFile", required = false) MultipartFile imageFile, //// Imagen opcional, si el usuario no sube una nueva imagen
            Model model,
             RedirectAttributes redirectAttributes){    

            //Obtener la URL de la imagen si es que existe
            String existingImageUrl = movieServices.findById(movie.getId()).getImg();


            //Validacion de la imagen
            if(imageFile == null || imageFile.isEmpty()){
                // Si no se sube una nueva imagen, mantener la imagen existente
                movie.setImg(existingImageUrl);
            } else {
                // Si se sube una nueva imagen, procesarla y actualizar la URL de la imagen
                String titleFormatted = movie.getName().replaceAll("[^a-zA-Z0-9]", "_");
                String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
                String extension = imageFile.getOriginalFilename() != null ? 
                imageFile.getOriginalFilename().substring(imageFile.getOriginalFilename().lastIndexOf('.')) 
                : ""; // Obtener la extensión del archivo de imagen

                String newFileName = titleFormatted + "_" + timestamp + extension; // nombre final del archivo de imagen

                //ruta de almacewnamiento de las imagenes
                String imageDir = "images/";
                Path fullPath = Paths.get(imageDir + newFileName);

                try {
                    // Guardar la nueva imagen en el sistema de archivos
                    Files.write(fullPath, imageFile.getBytes());
                    // establecer el nuevo nombre del archivo de imagen en la entidad Movie, para actualizar la URL de la imagen en la base de datos
                    movie.setImg(newFileName);
                } catch (IOException e) {
                    e.printStackTrace();
                    redirectAttributes.addFlashAttribute("errorMessage", "Failed to upload image!");
                    return "formMovie";
                }
            }

              if(result.hasErrors()){
                // Si hay errores de validacion, mostrar el formulario nuevamente con los errores,
                // utilizando el objeto BindingResult para mostrar los errores en la vista
                model.addAttribute("vendors", vendorServices.findVendors());
                model.addAttribute("genres", genreService.findGenres());
               
                return "formMovie";
            }

            //Guardad la pelicula en la base de datos
            movieServices.saveMovie(movie);

            redirectAttributes.addFlashAttribute("successMessage", "Movie updated successfully!");

            return "redirect:/moviesDetails/" + movie.getId();
           
        }
}
