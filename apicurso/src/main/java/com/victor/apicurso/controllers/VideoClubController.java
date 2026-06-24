/*
package com.victor.apicurso.controllers;

import com.victor.apicurso.ApicursoApplication;
import com.victor.apicurso.Models.MovieModel;
import com.victor.apicurso.Models.VideoClubModel;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


@RestController
    @RequestMapping("/apicurso")
    public class VideoClubController{
*/
/*
        @GetMapping("/videoclub")
        public List<VideoClubModel> getAllRents(){

            System.out.println("Lanzado método getAllRents");


            return ApicursoApplication.videoClubModels;

        }*//*


    @GetMapping("/videoclub")//Misma línea que la comentada abajo
    //@RequestMapping(path = "/movies", method = RequestMethod.GET)
    public List<MovieModel> getMovies(){

        System.out.println("Lanzado metodo getMovies");

        return ApicursoApplication.movieModels;//Devuelve la lista entera

    }


    @GetMapping("/videoclub/{id}")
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

    /// Obtener una lista de alquileres


        @GetMapping("/videoclub/alquiler")//Misma línea que la comentada abajo
        //@RequestMapping(path = "/movies", method = RequestMethod.GET)
        public List<VideoClubModel> getRents(){

            System.out.println("Lanzado metodo averlosalquilere");

            List<VideoClubModel> result = new ArrayList<>();

            for (VideoClubModel peli : ApicursoApplication.videoClubModels){

                    System.out.println("Pilicula alquilada encontrada");
                    result.add(peli);

            }

            return result;//Devuelve la lista entera

        }

    /// Crear una lista de alquileres [post]

*/
/*
    @PostMapping ("/videoclub/alquilar")
    public VideoClubModel createRentList(
            @RequestBody List<MovieModel> rentListToCreate
    ){
        System.out.println("Crear peli1");
        //System.out.println("El id de la lista es: " + rentListToCreate.getId());

        for (MovieModel peli : ApicursoApplication.movieModels){

            peli.setRented(true);

            rentListToCreate.add(peli);

        }

        VideoClubModel result = new VideoClubModel("2", rentListToCreate);



   *//*

*/
/*     System.out.println("El nombre de la peli a crear es: " + rentListToCreate.);
        System.out.println("La duración de la película a crear es: " + movieToCreate.getRunningTime());*//*
*/
/*


        for (int i = 0; i <= rentListToCreate.toArray().length; i++){
            System.out.println(rentListToCreate);
        }

        return result;
    }
*//*



    @PostMapping("/videoclub/alquilar")
    public VideoClubModel createRentList(@RequestBody List<MovieModel> rentListToCreate) {
        System.out.println("Iniciando proceso de alquiler...");

        // 1. Recorrer SOLO las películas que el usuario ha enviado para alquilar
        for (MovieModel peliEnviada : rentListToCreate) {

            // 2. Buscar esa película en nuestro catálogo global por su ID
            for (MovieModel peliCatalogo : ApicursoApplication.movieModels) {
                if (peliCatalogo.getId().equals(peliEnviada.getId())) {
                    peliCatalogo.setRented(true); // Marcar como alquilada en el catálogo
                    System.out.println("Película marcada como alquilada: " + peliCatalogo.getId());
                }
            }
        }

        // 3. Crear el registro del videoclub (Simulamos un ID único "2")
        VideoClubModel result = new VideoClubModel("2", rentListToCreate);

        // 4. Bucle corregido para logs (evita IndexOutOfBoundsException)
        for (int i = 0; i < rentListToCreate.size(); i++) {
            System.out.println("Película en el ticket: " + rentListToCreate.get(i).getId());
        }

        return result;
    }


    /// Obtener alquileres con id pelicula [get]

    /// Borrar un alquiler {poner las peliculas disponibles}

    /// Obtener alquileres con id pelicula [get]
    @GetMapping("/videoclub/alquiler/pelicula/{movieId}")
    public List<VideoClubModel> getRentsByMovieId(@PathVariable String movieId) {
        System.out.println("Buscando alquileres que contengan la película con ID: " + movieId);
        List<VideoClubModel> result = new ArrayList<>();

        // Recorremos todos los alquileres existentes
        for (VideoClubModel alquiler : ApicursoApplication.videoClubModels) {
            // Buscamos si la película solicitada está dentro de este alquiler específico
            for (MovieModel peli : alquiler.getListaPelisAlqiladas()) { // Asumo que tienes un getMovies() o similar
                if (peli.getId().equals(movieId)) {
                    System.out.println("Alquiler encontrado para la película!");
                    result.add(alquiler);
                    break; // Salimos del bucle interno para no duplicar si estuviera repetida
                }
            }
        }
        return result;
    }

    /// Borrar un alquiler {poner las peliculas disponibles}
    @DeleteMapping("/videoclub/alquiler/{rentId}")
    public String deleteRent(@PathVariable String rentId) {
        System.out.println("Intentando borrar el alquiler con ID: " + rentId);
        VideoClubModel alquilerAELiminar = null;

        // 1. Buscar el alquiler por su ID
        for (VideoClubModel alquiler : ApicursoApplication.videoClubModels) {
            if (alquiler.getId().equals(rentId)) { // Asumo que VideoClubModel tiene getId()
                alquilerAELiminar = alquiler;
                break;
            }
        }

        // 2. Si el alquiler existe, liberamos las películas y lo borramos
        if (alquilerAELiminar != null) {
            // Ponemos todas las películas de este alquiler como disponibles (rented = false)
            for ((MovieModel peli : alquiler.getListaPelisAlqiladas()) {
                for (MovieModel peliCatalogo : ApicursoApplication.movieModels) {
                    if (peliCatalogo.getId().equals(peliAlquilada.getId())) {
                        peliCatalogo.setRented(false);
                        System.out.println("Película liberada (disponible): " + peliCatalogo.getId());
                    }
                }
            }

            // Eliminar el alquiler de la lista global
            ApicursoApplication.videoClubModels.remove(alquilerAELiminar);
            return "Alquiler " + rentId + " eliminado con éxito y películas liberadas.";
        }

        return "No se encontró ningún alquiler con el ID: " + rentId;
    }


}



*/
