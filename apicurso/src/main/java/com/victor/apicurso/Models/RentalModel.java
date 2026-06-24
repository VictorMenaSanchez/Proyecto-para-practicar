package com.victor.apicurso.Models;
import java.util.List;
public class RentalModel {





        private String id;
        private List<String> movies;

        public RentalModel() {
        }

        public RentalModel(String id, List<String> movies) {
            this.id = id;
            this.movies = movies;
        }

        public String getId() {
            return id;
        }

        public List<String> getMovies() {
            return movies;
        }

        public void setId(String id) {
            this.id = id;
        }

        public void setMovies(List<String> movies) {
            this.movies = movies;
        }
    }

