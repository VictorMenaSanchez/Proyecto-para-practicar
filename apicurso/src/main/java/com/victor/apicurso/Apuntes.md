# Documentación Detallada: API de Películas (Spring Boot)

Esta guía explica detalladamente la arquitectura y el funcionamiento de cada método HTTP implementado en el controlador `MovieController` para la gestión del catálogo de películas.

---

## 1. Obtener todas las películas (`@GetMapping`)

### Propósito Teórico
El método **GET** se utiliza exclusivamente para **consultar y recuperar información** del servidor. No debe modificar el estado de los datos bajo ninguna circunstancia (es un método seguro e idempotente).

### Código implementado
```java
@GetMapping("/movies")
public List<MovieModel> getMovies(){
    System.out.println("Lanzado metodo getMovies");
    return ApicursoApplication.movieModels; // Devuelve la lista entera
}
```

#### ¿Qué hace paso a paso?
1. **Ruta:** Escucha peticiones HTTP GET en la URL `/movies`.
2. **Acceso a Datos:** Accede directamente a la lista estática global `movieModels` definida en la clase principal de la aplicación.
3. **Retorno:** Spring Boot convierte automáticamente la lista de objetos Java (`List<MovieModel>`) a formato **JSON** (un array de objetos) gracias a la anotación `@RestController`.

---

## 2. Obtener una película por ID (`@GetMapping` con Path Variable)

### Propósito Teórico
Variación de GET utilizada para **localizar un único recurso específico** dentro de una colección, empleando un identificador único incrustado en la ruta de la URL.

### Código implementado
```java
@GetMapping("/movies/{id}")
public MovieModel getModelById(
    @PathVariable String id
){
    System.out.println("Coger peliculA BY ID");
    System.out.println("La id de la película a buscar es: " + id);

    MovieModel result = new MovieModel();

    for (MovieModel movie : ApicursoApplication.movieModels){
        if (movie.getId().equals(id)){
            System.out.println("Pelicula encontrada!");
            result = movie;
            break; // Optimización: detiene la búsqueda al encontrar el id único
        }
    }
    return result;
}
```

#### ¿Qué hace paso a paso?
1. **Captura dinámicamente el ID (`@PathVariable`):** Al definir la ruta como `/movies/{id}`, todo valor que se coloque después de `/movies/` (ej: `/movies/2`) se inyecta en la variable de tipo `String id`.
2. **Inicialización de rescate:** Crea un objeto `MovieModel` vacío por defecto (`result`).
3. **Búsqueda (Bucle for-each):** Recorre la lista de películas comparando el ID de cada elemento (`movie.getId()`) con el ID solicitado empleando `.equals()`.
4. **Asignación:** Si encuentra coincidencia, guarda esa película en la variable `result`.
5. **Retorno:** Devuelve la película encontrada en formato JSON (o el objeto vacío si no hubo coincidencias).

---

## 3. Crear una nueva película (`@PostMapping`)

### Propósito Teórico
El método **POST** se utiliza para **enviar datos al servidor con el fin de crear un nuevo recurso**. No es idempotente, lo que significa que hacer la misma petición múltiples veces creará múltiples registros duplicados.

### Código implementado
```java
@PostMapping("/movies")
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
```

#### ¿Qué hace paso a paso?
1. **Procesamiento del Payload (`@RequestBody`):** Spring lee el cuerpo (body) de la petición HTTP entrante (que viene en JSON), mapea de forma automática sus claves (`id`, `name`, `runningTime`) y construye un objeto Java de tipo `MovieModel`.
2. **Inserción:** Agrega el objeto recién creado a la lista en memoria utilizando el método `.add()`.
3. **Retorno:** Devuelve el propio objeto creado al cliente como confirmación de éxito de la operación.

---

## 4. Eliminar una película (`@DeleteMapping`)

### Propósito Teórico
El método **DELETE** se encarga de **remover de forma permanente un recurso** del servidor utilizando su identificador único.

### Código implementado
```java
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
```

#### ¿Qué hace paso a paso?
1. **Captura del ID:** Extrae de la URL el ID del elemento que se desea borrar.
2. **Búsqueda del elemento:** Ejecuta un bucle por toda la colección para encontrar la instancia exacta del objeto que coincide con el ID.
3. **Remoción física:** Utiliza el método `.remove(result)` de la lista de Java para descartar el objeto de la memoria de la aplicación.
4. **Retorno:** Devuelve una última representación JSON del objeto que acaba de ser eliminado.

---

## 5. Actualización completa (`@PutMapping`)

### Propósito Teórico
El método **PUT** se utiliza para la **actualización completa o reemplazo** de un recurso existente. Se envía el objeto completo con su nuevo estado sobreescribiendo el anterior.

### Código implementado
```java
@PutMapping("/movies/{id}")
public MovieModel putMovie(
        @PathVariable String id,
        @RequestBody MovieModel updatedMovie
) {
    System.out.println("Actualizando peli completa (PUT) con ID: " + id);
    
    MovieModel result = null;
    for (MovieModel movie : ApicursoApplication.movieModels) {
        if (movie.getId().equals(id)) {
            movie.setName(updatedMovie.getName());
            movie.setRunningTime(updatedMovie.getRunningTime());
            result = movie;
            System.out.println("Pelicula reemplazada por completo!");
        }
    }
    return result;
}
```

#### ¿Qué hace paso a paso?
1. **Localización:** Busca la película por su ID a través de la ruta.
2. **Reemplazo total:** Al encontrarla, fuerza la sobreescritura de **todas** sus propiedades (`name` y `runningTime`) con los nuevos datos recibidos en el Body JSON.

---

## 6. Actualización parcial (`@PatchMapping`)

### Propósito Teórico
El método **PATCH** se utiliza para aplicar **modificaciones parciales**. Únicamente se transmiten desde el cliente los campos específicos que se desean alterar, manteniendo el resto intactos.

### Código implementado
```java
@PatchMapping("/movies/{id}")
public MovieModel patchMovie(
        @PathVariable String id,
        @RequestBody MovieModel partialMovie
) {
    System.out.println("Modificando campos parciales (PATCH) de la peli con ID: " + id);
    
    MovieModel result = null;
    for (MovieModel movie : ApicursoApplication.movieModels) {
        if (movie.getId().equals(id)) {
            if (partialMovie.getName() != null) {
                movie.setName(partialMovie.getName());
            }
            if (partialMovie.getRunningTime() != 0) { 
                movie.setRunningTime(partialMovie.getRunningTime());
            }
            result = movie;
            System.out.println("Campos específicos actualizados!");
        }
    }
    return result;
}
```

#### ¿Qué hace paso a paso?
1. **Evaluación condicional:** Recorre la lista buscando el ID y evalúa si las propiedades recibidas en el body vienen informadas (`!= null` o `!= 0`).
2. **Fusión selectiva:** Si un campo viene vacío en el JSON (es decir, el cliente no lo quiere cambiar), se ignora el `if` y la propiedad original del recurso se preserva intacta.

---

## 7. Obtener películas por duración (`@GetMapping` filtrado)

### Propósito Teórico
Variación de GET diseñada para aplicar **criterios de filtrado o búsqueda** sobre una colección. En este caso se altera la ruta estática para **evitar un conflicto de ambigüedad** en Spring Boot frente al endpoint de búsqueda por ID (`/movies/{id}`), ya que ambas estructuras coinciden en el patrón `/movies/*`. Adicionalmente, se adapta la lógica para retornar una colección con todas las coincidencias.

### Código implementado
```java
@GetMapping("/movies/duration/{time}")
public List<MovieModel> getLargestMovie(
        @PathVariable int time
){
    System.out.println("Pelis más largaz que x");
    System.out.println("La/s películas más largas es: " + time);

    List<MovieModel> result = new ArrayList<>();

    for (MovieModel movie : ApicursoApplication.movieModels){
        if (movie.getRunningTime() >= time){
            System.out.println("Pelicula encontrada!");
            result.add(movie); // Agrega todos los elementos que cumplan la condición
        }
    }
    return result;
}
```

#### ¿Qué hace paso a paso?
1. **Resolución de Ambigüedad:** Al declarar la ruta explícita `/movies/duration/{time}`, Spring diferencia inequívocamente este endpoint del buscador por ID `/movies/{id}`.
2. **Captura y tipado numérico:** Extrae de la URL el fragmento final y lo convierte automáticamente a un tipo primitivo `int time`.
3. **Acumulación de resultados:** Inicializa una lista dinámica vacía (`List<MovieModel>`).
4. **Evaluación de condición:** El bucle itera el catálogo general y valida individualmente si el atributo `runningTime` supera o iguala la cifra límite introducida.


---

## Apéndice: Guía de Parámetros en Spring Boot (Arquitectura de Red)

Al diseñar una API REST, la forma en que el cliente envía los datos al servidor define la semántica y la limpieza de tus endpoints. A continuación, se detallan las cuatro anotaciones principales para la captura de datos en los controladores:

### 1. `@RequestBody` (Cuerpo de la Petición)
* **Propósito:** Capturar datos complejos estructurados que viajan ocultos en el cuerpo del mensaje HTTP.
* **Uso Principal:** Operaciones de creación o modificación masiva de datos mediante métodos **POST**, **PUT** y **PATCH**.
* **Obligatoriedad:** Requerido por defecto (`required = true`). Si el JSON enviado no coincide con la estructura de la clase Java, Spring arrojará un error `400 Bad Request`.
* **Ejemplo en tu API:** El método `createMovie` lo utiliza para transformar un JSON entrante en un objeto de tipo `MovieModel`.

### 2. `@PathVariable` (Variables de Ruta)
* **Propósito:** Extraer valores dinámicos que forman parte de la propia estructura de la dirección URL de manera secuencial.
* **Uso Principal:** Identificar de forma única y unívoca un recurso específico dentro de una colección. Es fundamental para cumplir con los estándares de diseño RESTful.
* **Obligatoriedad:** Estrictamente **obligatorio**. Si se omite el valor en la URL, el servidor responderá con un error `404 Not Found` al no coincidir la ruta de navegación.
* **Ejemplo en tu API:** `/movies/{id}` extrae directamente el identificador para realizar búsquedas o eliminaciones atómicas.

### 3. `@RequestParam` (Parámetros de Consulta o Query Params)
* **Propósito:** Capturar pares de clave-valor que se añaden al final de la URL tras el símbolo de interrogación `?` (separados entre sí por `&`).
* **Uso Principal:** Aplicar filtros dinámicos, criterios de ordenación (`sort`), búsquedas de texto y paginación de resultados.
* **Obligatoriedad:** **Opcional por diseño** (configurando `required = false`). Permite definir valores por defecto con la propiedad `defaultValue`.
* **Ejemplo Sintáctico:** `/movies?genre=action&limit=10` permite filtrar el catálogo sin alterar la ruta base de la API.

### 4. `@RequestHeader` (Cabeceras HTTP)
* **Propósito:** Leer metadatos contextuales de la petición enviados por el cliente que no pertenecen al contenido del negocio en sí.
* **Uso Principal:** Mecanismos de seguridad (tokens Bearer / OAuth2), control de versiones de la API, negociación del idioma del contenido (`Accept-Language`) o tipos de codificación.
* **Obligatoriedad:** Configurable. Se utiliza principalmente para lógicas transversales y de infraestructura (seguridad y auditoría).
* **Ejemplo Sintáctico:** `Authorization: Bearer xyz123` enviado de forma transparente en la cabecera oculta de la petición.

---


