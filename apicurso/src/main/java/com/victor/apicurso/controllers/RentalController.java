package com.victor.apicurso.controllers;
import com.victor.apicurso.ApicursoApplication;
import com.victor.apicurso.Models.MovieModel;
import com.victor.apicurso.Models.RentalModel;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/apicurso")
public class RentalController {

    @GetMapping("/rentals")
    public List<RentalModel> getAllRentals() {

        System.out.println("Obteniendo todos los alquileres");

        return ApicursoApplication.rentalModels;
    }

    @GetMapping("/rentals/{id}")
    public RentalModel getRentalById(
            @PathVariable String id
    ) {

        for (RentalModel rental : ApicursoApplication.rentalModels) {

            if (rental.getId().equals(id)) {
                return rental;
            }
        }

        return null;
    }

    @GetMapping("/rentals/movie/{movieId}")
    public List<RentalModel> getRentalsByMovieId(
            @PathVariable String movieId
    ) {

        List<RentalModel> result = new ArrayList<>();

        for (RentalModel rental : ApicursoApplication.rentalModels) {

            if (rental.getMovies().contains(movieId)) {
                result.add(rental);
            }
        }

        return result;
    }

    @PostMapping("/rentals")
    public RentalModel createRental(
            @RequestBody List<String> movieIds
    ) {

        for (String movieId : movieIds) {

            MovieModel movieFound = null;

            for (MovieModel movie : ApicursoApplication.movieModels) {

                if (movie.getId().equals(movieId)) {
                    movieFound = movie;
                    break;
                }
            }

            if (movieFound == null) {

                System.out.println("Película no encontrada");

                return null;
            }

            if (!movieFound.isAvailable()) {

                System.out.println("Película no disponible");

                return null;
            }
        }

        for (String movieId : movieIds) {

            for (MovieModel movie : ApicursoApplication.movieModels) {

                if (movie.getId().equals(movieId)) {

                    movie.setAvailable(false);

                    System.out.println(
                            "Película alquilada: "
                                    + movie.getName()
                    );
                }
            }
        }

        String rentalId =
                String.valueOf(
                        ApicursoApplication.rentalModels.size() + 1
                );

        RentalModel rental =
                new RentalModel(
                        rentalId,
                        movieIds
                );

        ApicursoApplication.rentalModels.add(rental);

        return rental;
    }

    @DeleteMapping("/rentals/{id}")
    public String deleteRental(
            @PathVariable String id
    ) {

        RentalModel rentalFound = null;

        for (RentalModel rental : ApicursoApplication.rentalModels) {

            if (rental.getId().equals(id)) {

                rentalFound = rental;

                break;
            }
        }

        if (rentalFound == null) {
            return "No existe ese alquiler";
        }

        for (String movieId : rentalFound.getMovies()) {

            for (MovieModel movie : ApicursoApplication.movieModels) {

                if (movie.getId().equals(movieId)) {

                    movie.setAvailable(true);

                    System.out.println(
                            "Película liberada: "
                                    + movie.getName()
                    );
                }
            }
        }

        return "Películas liberadas correctamente";
    }
}