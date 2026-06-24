# Práctica REST API Videoclub - Recurso Rental

## Objetivo

Implementar un nuevo recurso llamado **Rental** (Alquiler) que permita gestionar los alquileres de películas dentro de una API REST desarrollada con Spring Boot.

La práctica consiste en:

* Obtener todos los alquileres.
* Obtener un alquiler por su ID.
* Obtener alquileres que contengan una película concreta.
* Crear alquileres validando la disponibilidad de las películas.
* Liberar las películas cuando un alquiler se elimina.

---

# Modelo MovieModel

El modelo de película debe contener la información de cada película y un campo que indique si está disponible para ser alquilada.

```java
public class MovieModel {

    private String id;
    private String name;
    private int runningTime;

    private boolean available;

    public MovieModel() {
    }

    public MovieModel(String id, String name, int runningTime) {
        this.id = id;
        this.name = name;
        this.runningTime = runningTime;
        this.available = true;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRunningTime() {
        return runningTime;
    }

    public void setRunningTime(int runningTime) {
        this.runningTime = runningTime;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
```

---

# Modelo RentalModel

Según el enunciado, el alquiler solamente debe almacenar:

* El ID del alquiler.
* Una lista con los IDs de las películas alquiladas.

```java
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

    public void setId(String id) {
        this.id = id;
    }

    public List<String> getMovies() {
        return movies;
    }

    public void setMovies(List<String> movies) {
        this.movies = movies;
    }
}
```

---

# Datos simulados en ApicursoApplication

Añadimos una lista estática para almacenar los alquileres.

```java
public static List<RentalModel> rentalModels;
```

Inicialización:

```java
rentalModels = getRentalModels();
```

Método de creación:

```java
public static List<RentalModel> getRentalModels() {

    List<RentalModel> result = new ArrayList<>();

    result.add(
        new RentalModel(
            "1",
            Arrays.asList("12", "13")
        )
    );

    return result;
}
```

---

# RentalController

## Obtener todos los alquileres

Endpoint:

```http
GET /apicurso/rentals
```

Código:

```java
@GetMapping("/rentals")
public List<RentalModel> getAllRentals() {

    return ApicursoApplication.rentalModels;

}
```

---

## Obtener alquiler por ID

Endpoint:

```http
GET /apicurso/rentals/{id}
```

Código:

```java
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
```

---

## Obtener alquileres por ID de película

Endpoint:

```http
GET /apicurso/rentals/movie/{movieId}
```

Código:

```java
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
```

---

# Crear alquiler

Endpoint:

```http
POST /apicurso/rentals
```

Body de ejemplo:

```json
[
    "1",
    "3",
    "5"
]
```

Pasos:

1. Comprobar que todas las películas existen.
2. Comprobar que todas están disponibles.
3. Marcar las películas como no disponibles.
4. Crear el alquiler.
5. Guardarlo en la colección.

Código:

```java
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
            return null;
        }

        if (!movieFound.isAvailable()) {
            return null;
        }
    }

    for (String movieId : movieIds) {

        for (MovieModel movie : ApicursoApplication.movieModels) {

            if (movie.getId().equals(movieId)) {
                movie.setAvailable(false);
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
```

---

# Eliminar alquiler

Según el enunciado:

> El alquiler NO debe borrarse.

Por tanto:

* Se liberan las películas.
* El alquiler permanece guardado.

Endpoint:

```http
DELETE /apicurso/rentals/{id}
```

Código:

```java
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
        return "Rental not found";
    }

    for (String movieId : rentalFound.getMovies()) {

        for (MovieModel movie : ApicursoApplication.movieModels) {

            if (movie.getId().equals(movieId)) {
                movie.setAvailable(true);
            }

        }

    }

    return "Movies released correctly";
}
```

---

# Resumen

La práctica implementa un sistema básico de alquileres utilizando Spring Boot y colecciones en memoria.

Los puntos más importantes son:

* Las películas tienen un campo `available`.
* Los alquileres almacenan únicamente IDs de películas.
* No se pueden alquilar películas no disponibles.
* Al crear un alquiler, las películas pasan a no disponibles.
* Al eliminar un alquiler, las películas vuelven a estar disponibles.
* El alquiler permanece almacenado para futuras consultas.

Con esta implementación se cumplen todos los requisitos especificados en el enunciado de la práctica.
