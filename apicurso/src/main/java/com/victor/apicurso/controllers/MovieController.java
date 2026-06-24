/*
package com.victor.apicurso.controllers;

import com.victor.apicurso.ApicursoApplication;
import com.victor.apicurso.Models.MovieModel;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
//El router registra todas las rutas
//El dispatcher comprueba el router y si está registrada la instancia llama a la función que toca

@RequestMapping("/apicurso")
public class MovieController {
    @GetMapping("/movies")//Misma línea que la comentada abajo
    //@RequestMapping(path = "/movies", method = RequestMethod.GET)
    public List<MovieModel> getMovies(){

        System.out.println("Lanzado metodo getMovies");

        return ApicursoApplication.movieModels;//Devuelve la lista entera

    }
*/
/*

    @GetMapping("/movies/{id}")
    public MovieModel getModelById(
        @PathVariable String id
       // @PathVariable int time
        //Request param porque puede ser opcional
        //@RequestParam int time
    ){
        System.out.println("Coger peliculA BY ID");
        System.out.println("La id de la película a buscar es: " + id);

        MovieModel result = new MovieModel();

        for (MovieModel movie : ApicursoApplication.movieModels){
            if (movie.getId().equals(id)){
                System.out.println("Pelicula encontrada!");
                result = movie;
            }
        }
        return result;
    }
*//*



    @GetMapping("/movies/time/{time}")
    public List<MovieModel> getLargestMovie(
            @PathVariable int time
    ){
        System.out.println("Pelis más largaz que x");
        System.out.println("La/s películas más largas es: " + time);

       List<MovieModel> result = new ArrayList<>();

        for (MovieModel movie : ApicursoApplication.movieModels){
            if (movie.getRunningTime() >= time){
                System.out.println("Pelicula encontrada!");
                result.add(movie);
            }
        }
        return result;
    }

    @PostMapping ("/movies")
    public MovieModel createMovie(
            @RequestBody MovieModel movieToCreate
    ){
        System.out.println("Crear peli1");
        System.out.println("El id de la peli a crear es: " + movieToCreate.getId());
        System.out.println("El nombre de la peli a crear es: " + movieToCreate.getName());
        System.out.println("La duración de la película a crear es: " + movieToCreate.getRunningTime());


        ApicursoApplication.movieModels.add(movieToCreate);

        return movieToCreate;
    }


    @GetMapping("/movies/{id}")
    public MovieModel getModelById(
            @PathVariable String id,
            // Marcamos 'required = false' para que sea opcional (como isset)
            @RequestParam(required = false) Integer time
    ){
        // Comprobamos si el parámetro NO fue enviado (equivalente a !isset)
        if (time == null){
            System.out.println("No se añadió tiempo, por lo que no se filtra por tiempo.");
        } else {
            System.out.println("Se busca filtrando también por tiempo: " + time);
        }

        System.out.println("Coger película BY ID");
        System.out.println("La id de la película a buscar es: " + id);

        // Buscar la película en la lista
        for (MovieModel movie : ApicursoApplication.movieModels){
            if (movie.getId().equals(id)){
                System.out.println("Película encontrada!");
                return movie; // Retorna directamente al encontrarla
            }
        }

        return null; // O una respuesta adecuada si no existe
    }


    @DeleteMapping("/movies/{id}")
    public MovieModel deleteMovie(
            @PathVariable String id
    ){
        System.out.println("Eliminar la  peliculA BY ID");
        System.out.println("La id de la película a eliminar es: " + id);

        MovieModel result = new MovieModel();

        for (MovieModel movie : ApicursoApplication.movieModels){
            if (movie.getId().equals(id)){
                System.out.println("Pelicula encontrada!");
                result = movie;
            }
        }
        ApicursoApplication.movieModels.remove(result);
        return result;
    }

    */
/*
     * Parámetros del Body: Opcionales u obligatorios según la acción; envían datos complejos para crear o actualizar recursos (POST/PUT).
     * Parámetros de Ruta (URL / Path): Obligatorios; forman parte de la estructura de la URL para identificar un recurso específico.
     * Parámetros del Header: Metadatos obligatorios u opcionales (como tokens de autenticación o formatos) comunes a múltiples peticiones.
     * Query String: Parámetros opcionales después del '?' para filtrar, ordenar o paginar resultados.
     *//*


    */
/**
     * GUÍA DE PARÁMETROS API (Recordatorio de Arquitectura):
     *
     * - @RequestBody  (Body): Datos del payload. Requeridos en POST/PUT para crear/editar.
     *                  Soportan estructuras complejas (JSON/Objetos Java).
     *
     * - @PathVariable (Path): Variables incrustadas en la ruta de la URL. Obligatorias.
     *                  Identifican de forma única un recurso (ej: /usuarios/{id}).
     *
     * - @RequestHeader (Header): Metadatos de la petición. Configuración global reutilizable.
     *                  Uso principal: Tokens de autenticación, idioma y tipos de contenido.
     *
     * - @RequestParam  (Query): Parámetros opcionales en la URL después del '?'.
     *                  Uso principal: Filtrado, ordenación, búsquedas y paginación.
     *//*





    @PutMapping("/movies/{id}")
    public MovieModel putMovie(
            @PathVariable String id,
            @RequestBody MovieModel updatedMovie
    ) {
        System.out.println("Actualizando peli completa (PUT) con ID: " + id);

        MovieModel result = null;
        for (MovieModel movie : ApicursoApplication.movieModels) {
            if (movie.getId().equals(id)) {
                // PUT reemplaza todas las propiedades del objeto encontrado
                movie.setName(updatedMovie.getName());
                movie.setRunningTime(updatedMovie.getRunningTime());
                result = movie;
                System.out.println("Pelicula reemplazada por completo!");
            }
        }
        return result;
    }

    @PatchMapping("/movies/{id}")
    public MovieModel patchMovie(
            @PathVariable String id,
            @RequestBody MovieModel partialMovie
    ) {
        System.out.println("Modificando campos parciales (PATCH) de la peli con ID: " + id);

        MovieModel result = null;
        for (MovieModel movie : ApicursoApplication.movieModels) {
            if (movie.getId().equals(id)) {
                // PATCH solo actualiza si el dato viene informado en el Body JSON
                if (partialMovie.getName() != null) {
                    movie.setName(partialMovie.getName());
                }
                if (partialMovie.getRunningTime() != 0) { // O != null si usas Integer
                    movie.setRunningTime(partialMovie.getRunningTime());
                }
                result = movie;
                System.out.println("Campos específicos actualizados!");
            }
        }
        return result;
    }


*/
/*
    @PostMapping("/movies/id")
    public MovieModel putMovie(
            @RequestBody MovieModel idMovie , @PathVariable String id
    ){
        System.out.println("Poniendo peli nueva");
    }

    *//*

}
*/
