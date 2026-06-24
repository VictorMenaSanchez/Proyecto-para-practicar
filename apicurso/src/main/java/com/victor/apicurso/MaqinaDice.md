# Explicación de los métodos HTTP utilizados

La API del videoclub sigue la arquitectura REST, donde cada operación sobre los recursos se realiza mediante un método HTTP específico.

---

# Método GET

El método **GET** se utiliza para obtener información del servidor sin modificar los datos almacenados.

En este proyecto se utiliza para:

* Obtener todos los alquileres.
* Obtener un alquiler concreto por su ID.
* Obtener los alquileres que contienen una película específica.

Ejemplos:

```http
GET /apicurso/rentals
```

Obtiene todos los alquileres registrados.

```http
GET /apicurso/rentals/1
```

Obtiene el alquiler cuyo ID es 1.

```http
GET /apicurso/rentals/movie/12
```

Obtiene todos los alquileres que contienen la película con ID 12.

En Spring Boot se implementa mediante la anotación:

```java
@GetMapping("/rentals")
```

---

# Método POST

El método **POST** se utiliza para crear nuevos recursos en el servidor.

En esta práctica se utiliza para crear un nuevo alquiler.

Antes de crear el alquiler se realizan varias comprobaciones:

1. Verificar que todas las películas existen.
2. Verificar que todas las películas están disponibles.
3. Marcar las películas como no disponibles.
4. Crear el alquiler.
5. Guardar el alquiler en la colección de alquileres.

Ejemplo:

```http
POST /apicurso/rentals
```

Body JSON:

```json
[
  "1",
  "2",
  "3"
]
```

En Spring Boot se implementa mediante:

```java
@PostMapping("/rentals")
```

y se recibe el contenido mediante:

```java
@RequestBody
```

---

# Método DELETE

El método **DELETE** se utiliza para eliminar o desactivar recursos.

Según el enunciado de esta práctica, el alquiler no debe eliminarse físicamente de la colección.

Lo que se hace es:

1. Buscar el alquiler.
2. Liberar las películas asociadas.
3. Marcar las películas como disponibles nuevamente.
4. Mantener el alquiler almacenado para futuras consultas.

Ejemplo:

```http
DELETE /apicurso/rentals/1
```

En Spring Boot se implementa mediante:

```java
@DeleteMapping("/rentals/{id}")
```

---

# Parámetros Path Variable

Algunos endpoints reciben información directamente en la URL.

Por ejemplo:

```http
GET /apicurso/rentals/1
```

El valor "1" se captura mediante:

```java
@PathVariable String id
```

Spring Boot extrae automáticamente el valor de la URL y lo almacena en la variable correspondiente.

---

# Request Body

Cuando se utiliza POST, los datos se envían dentro del cuerpo de la petición HTTP.

Ejemplo:

```json
[
  "1",
  "2",
  "3"
]
```

Spring Boot convierte automáticamente el JSON recibido en un objeto Java gracias a la anotación:

```java
@RequestBody
```

Ejemplo:

```java
public RentalModel createRental(
    @RequestBody List<String> movieIds
)
```

---

# Resumen de endpoints

| Método HTTP | Endpoint                          | Función                          |
| ----------- | --------------------------------- | -------------------------------- |
| GET         | /apicurso/rentals                 | Obtener todos los alquileres     |
| GET         | /apicurso/rentals/{id}            | Obtener un alquiler por ID       |
| GET         | /apicurso/rentals/movie/{movieId} | Obtener alquileres por película  |
| POST        | /apicurso/rentals                 | Crear un alquiler                |
| DELETE      | /apicurso/rentals/{id}            | Liberar películas de un alquiler |

---

# Conclusión

La API implementa una arquitectura REST sencilla utilizando Spring Boot. Cada operación utiliza el método HTTP más adecuado para representar la acción que se desea realizar sobre los recursos del videoclub. Esto permite mantener una estructura clara, escalable y fácil de mantener.
