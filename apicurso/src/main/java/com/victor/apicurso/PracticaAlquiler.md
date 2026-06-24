## Práctica: Recurso Alquiler

La práctica consiste en crear el recurso `alquiler`: colección, peticiones REST y código necesario.

### Clases necesarias
- **RentalModel**
    - `id` tipo `String`
    - `movies` tipo `List<String>` // Contiene las Ids de las películas
- **RentalController**

### Peticiones REST
Definiendo una combinación de URL y método http acorde con REST, preparar las siguientes peticiones:

- Obtener todos los alquileres.
- Obtener un alquiler en base a su id.
- Obtener alquileres en base a la id de una película (puede haber varios alquileres que tengan la misma película).
- Crear un alquiler, para lo que será necesario:
    - Refactorizar el modelo de `Movie` y añadirle un campo booleano `"available"`, por defecto a `true`.
    - Comprobar que las ids de películas propuestas para el alquiler se corresponden con películas disponibles (`available` es `true`).
    - Poner las películas del alquiler como no disponibles.
    - Crear el alquiler.
- Borrar un alquiler, para lo que será necesario:
    - Poner las películas que lo componen a disponible.
    - El alquiler en si no se borrará, quedando para poder consultarlo.

> **NOTA**: Simular el conjunto de alquileres de forma similar a las películas.
¿Quieres que te haga lo mismo con el de "plato" de antes?