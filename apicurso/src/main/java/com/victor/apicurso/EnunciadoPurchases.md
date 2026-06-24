Aquí tienes el `instrucciones.md` listo para copiar y pegar. Sigue tu arquitectura actual: solo `models`, `controller`, `services` y `main`.
# Instrucciones paso a paso: User y Purchase

Usamos la misma arquitectura que tienes en `Product`: lista estática en `main`, lógica en `Services`, rutas en `Controller`, datos en `Models`.

---

## PARTE 1: PRÁCTICA RECURSO USER

### 1. Estructura de carpetas que debes tener
http://com.victor.apicurso
├── Models/UserModel.java
├── Services/UserService.java
├── controllers/UserController.java
└── http://ApicursoApplication.java

### 2. Paso 1: Crear UserModel.java
**Qué hace**: Define cómo se ve un usuario. Solo datos + getters/setters. Sin lógica.

**Código completo:**
```java
package com.victor.apicurso.Models;

import com.fasterxml.jackson.annotation.JsonCreator;

public class UserModel {

    private String id;
    private String name;
    private int age;

    @JsonCreator
    public UserModel() {
    }

    public UserModel(String id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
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

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
*Por qué así*: `JsonCreator` permite que Spring convierta el JSON del POST/PUT en un objeto `UserModel`. Los getters/setters son obligatorios para que Jackson pueda leer/escribir.

### 3. Paso 2: Añadir lista estática en http://ApicursoApplication.java
*Qué hace*: Simula la base de datos con un array estático.

*Añade esto en la clase `ApicursoApplication`:*
public static List<UserModel> userModels;

private static List<UserModel> getUserModels() {
    List<UserModel> result = new ArrayList<>();
    result.add(new UserModel("1", "Ana", 25));
    result.add(new UserModel("2", "Luis", 19));
    result.add(new UserModel("3", "Maria", 30));
    return result;
}
*Y en el `main()`, después de inicializar los demás:*
ApicursoApplication.userModels = ApicursoApplication.getUserModels();
*Por qué aquí*: Así cuando arranca Spring Boot, la lista ya tiene datos. `UserService` leerá de `ApicursoApplication.userModels` igual que haces con `productModels`.

### 4. Paso 3: Crear http://UserService.java
*Qué hace*: Toda la lógica de negocio. El controller solo llama aquí.

*Código completo:*
package com.victor.apicurso.Services;

import com.victor.apicurso.ApicursoApplication;
import com.victor.apicurso.Models.UserModel;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {

    public List<UserModel> findAll(Integer age) {
        System.out.println("Metodo findAll en UserService");
        List<UserModel> users = ApicursoApplication.userModels;
        
        if (age != null) {
            return users.stream()
                    .filter(u -> u.getAge() == age)
                    .collect(Collectors.toList());
        }
        return users;
    }

    public Optional<UserModel> findById(String id) {
        System.out.println("Buscando usuario por id: " + id);
        for (UserModel user : ApicursoApplication.userModels) {
            if (user.getId().equals(id)) {
                return Optional.of(user);
            }
        }
        return Optional.empty();
    }

    public Optional<UserModel> createUser(UserModel newUser) {
        System.out.println("Creando usuario");
        // Validación: nombre no puede contener ñ
        if (newUser.getName().toLowerCase().contains("ñ")) {
            System.out.println("Nombre contiene ñ, no permitido");
            return Optional.empty();
        }
        ApicursoApplication.userModels.add(newUser);
        return Optional.of(newUser);
    }

    public Optional<UserModel> updateUser(String id, UserModel updatedUser) {
        System.out.println("Actualizando usuario id: " + id);
        for (UserModel user : ApicursoApplication.userModels) {
            if (user.getId().equals(id)) {
                // Validación: no actualizar si edad actual < 21
                if (user.getAge() < 21) {
                    System.out.println("Usuario menor de 21, no se puede actualizar");
                    return Optional.empty();
                }
                user.setName(updatedUser.getName());
                user.setAge(updatedUser.getAge());
                return Optional.of(user);
            }
        }
        return Optional.empty();
    }

    public Optional<UserModel> deleteUser(String id) {
        System.out.println("Borrando usuario id: " + id);
        Optional<UserModel> userToDelete = findById(id);
        if (userToDelete.isPresent()) {
            ApicursoApplication.userModels.remove(userToDelete.get());
            return userToDelete;
        }
        return Optional.empty();
    }
}
*Explicación clave*:
1. `findAll(Integer age)`: Si viene `age` por query param, filtramos con `stream().filter()`. Si no, devolvemos todos.
2. `createUser`: Validamos `name.contains("ñ")`. Si falla, devolvemos `Optional.empty()` para que el controller sepa que falló.
3. `updateUser`: Comprobamos `user.getAge() < 21` ANTES de actualizar. El enunciado dice "edad actual".
4. `deleteUser`: Devolvemos el usuario borrado para que el controller lo muestre.

### 5. Paso 4: Crear http://UserController.java
*Qué hace*: Expone los endpoints REST. Solo recibe peticiones y devuelve respuestas.

*Código completo:*
package com.victor.apicurso.controllers;

import com.victor.apicurso.Models.UserModel;
import com.victor.apicurso.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/apicurso")
public class UserController {

    @Autowired
    UserService userService;

    @GetMapping("/users")
    public ResponseEntity<List<UserModel>> getUsers(@RequestParam(required = false) Integer age) {
        System.out.println("GET /users");
        return new ResponseEntity<>(
            this.userService.findAll(age),
            HttpStatus.OK
        );
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<Object> getUserById(@PathVariable String id) {
        System.out.println("GET /users/" + id);
        Optional<UserModel> result = this.userService.findById(id);
        return new ResponseEntity<>(
            result.isPresent() ? result.get() : "Usuario no encontrado",
            result.isPresent() ? HttpStatus.OK : HttpStatus.NOT_FOUND
        );
    }

    @PostMapping("/users")
    public ResponseEntity<Object> createUser(@RequestBody UserModel user) {
        System.out.println("POST /users");
        Optional<UserModel> result = this.userService.createUser(user);
        return new ResponseEntity<>(
            result.isPresent() ? result.get() : "No se permite nombre con ñ",
            result.isPresent() ? HttpStatus.CREATED : HttpStatus.BAD_REQUEST
        );
    }

    @PutMapping("/users/{id}")
    public ResponseEntity<Object> updateUser(@PathVariable String id, @RequestBody UserModel user) {
        System.out.println("PUT /users/" + id);
        Optional<UserModel> result = this.userService.updateUser(id, user);
        return new ResponseEntity<>(
            result.isPresent() ? result.get() : "Usuario menor de 21 o no encontrado",
            result.isPresent() ? HttpStatus.OK : HttpStatus.BAD_REQUEST
        );
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<Object> deleteUser(@PathVariable String id) {
        System.out.println("DELETE /users/" + id);
        Optional<UserModel> deleted = this.userService.deleteUser(id);
        return new ResponseEntity<>(
            deleted.isPresent() ? deleted.get() : "Usuario no encontrado",
            deleted.isPresent() ? HttpStatus.OK : HttpStatus.NOT_FOUND
        );
    }
}
*Endpoints para probar en Thunder Client*:
- `GET http://localhost:8080/apicurso/users`
- `GET http://localhost:8080/apicurso/users?age=25`
- `GET http://localhost:8080/apicurso/users/1`
- `POST http://localhost:8080/apicurso/users` Body JSON: `{"id":"4","name":"Pedro","age":28}`
- `PUT http://localhost:8080/apicurso/users/1` Body JSON: `{"name":"Ana Maria","age":26}`
- `DELETE http://localhost:8080/apicurso/users/2`

---

## PARTE 2: PRÁCTICA RECURSO PURCHASE/COMPRA

### 1. Paso 1: Crear http://PurchaseModel.java
*Qué hace*: Representa una compra. `purchaseItems` es un `Map<String, Integer>` donde key=idProducto, value=cantidad.

*Código completo:*
package com.victor.apicurso.Models;

import com.fasterxml.jackson.annotation.JsonCreator;
import java.util.Map;

public class PurchaseModel {

    private String id;
    private String userId;
    private float amount;
    private Map<String, Integer> purchaseItems;

    @JsonCreator
    public PurchaseModel() {
    }

    public PurchaseModel(String id, String userId, float amount, Map<String, Integer> purchaseItems) {
        this.id = id;
        this.userId = userId;
        this.amount = amount;
        this.purchaseItems = purchaseItems;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public float getAmount() {
        return amount;
    }

    public void setAmount(float amount) {
        this.amount = amount;
    }

    public Map<String, Integer> getPurchaseItems() {
        return purchaseItems;
    }

    public void setPurchaseItems(Map<String, Integer> purchaseItems) {
        this.purchaseItems = purchaseItems;
    }
}
### 2. Paso 2: Añadir lista en http://ApicursoApplication.java
public static List<PurchaseModel> purchaseModels;

private static List<PurchaseModel> getPurchaseModels() {
    return new ArrayList<>();
}
Y en `main()`:
ApicursoApplication.purchaseModels = ApicursoApplication.getPurchaseModels();
### 3. Paso 3: Crear http://PurchaseService.java
*Qué hace*: Lógica de validaciones antes de crear la compra.

*Código completo:*
package com.victor.apicurso.Services;

import com.victor.apicurso.ApicursoApplication;
import com.victor.apicurso.Models.ProductModel;
import com.victor.apicurso.Models.PurchaseModel;
import com.victor.apicurso.Models.UserModel;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class PurchaseService {

    public List<PurchaseModel> findAll() {
        System.out.println("Obteniendo todas las compras");
        return ApicursoApplication.purchaseModels;
    }

    public Optional<Object> createPurchase(PurchaseModel purchase) {
        System.out.println("Creando compra id: " + purchase.getId());

        // 1. Validar que id de compra no exista
        for (PurchaseModel p : ApicursoApplication.purchaseModels) {
            if (p.getId().equals(purchase.getId())) {
                return Optional.of("Error: Ya existe una compra con id " + purchase.getId());
            }
        }

        // 2. Validar que el usuario exista
        Optional<UserModel> user = Optional.empty();
        for (UserModel u : ApicursoApplication.userModels) {
            if (u.getId().equals(purchase.getUserId())) {
                user = Optional.of(u);
                break;
            }
        }
        if (user.isEmpty()) {
            return Optional.of("Error: Usuario con id " + purchase.getUserId() + " no existe");
        }

        // 3. Validar que todos los productos existan y calcular total
        float total = 0;
        for (String productId : purchase.getPurchaseItems().keySet()) {
            Optional<ProductModel> product = Optional.empty();
            for (ProductModel prod : ApicursoApplication.productModels) {
                if (prod.getId().equals(productId)) {
                    product = Optional.of(prod);
                    break;
                }
            }
            if (product.isEmpty()) {
                return Optional.of("Error: Producto con id " + productId + " no existe");
            }
            int cantidad = purchase.getPurchaseItems().get(productId);
            total += product.get().getPrice() * cantidad;
        }

        // Si pasa todas las validaciones
        purchase.setAmount(total);
        ApicursoApplication.purchaseModels.add(purchase);
        return Optional.of(purchase);
    }
}
*Explicación clave*:
1. Devuelvo `Optional<Object>` porque si falla devuelvo `String` con el mensaje de error, si va bien devuelvo `PurchaseModel`.
2. Validaciones en orden: id repetida → usuario existe → productos existen.
3. Solo devuelvo el primer error encontrado, como pide el enunciado.
4. El `total` se calcula recorriendo `purchaseItems` y multiplicando `price * cantidad`.

### 4. Paso 4: Crear http://PurchaseController.java
package com.victor.apicurso.controllers;

import com.victor.apicurso.Models.PurchaseModel;
import com.victor.apicurso.Services.PurchaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/apicurso")
public class PurchaseController {

    @Autowired
    PurchaseService purchaseService;

    @GetMapping("/purchases")
    public ResponseEntity<List<PurchaseModel>> getPurchases() {
        System.out.println("GET /purchases");
        return new ResponseEntity<>(
            this.purchaseService.findAll(),
            HttpStatus.OK
        );
    }

    @PostMapping("/purchases")
    public ResponseEntity<Object> createPurchase(@RequestBody PurchaseModel purchase) {
        System.out.println("POST /purchases");
        Optional<Object> result = this.purchaseService.createPurchase(purchase);
        
        if (result.isPresent()) {
            if (result.get() instanceof PurchaseModel) {
                return new ResponseEntity<>(result.get(), HttpStatus.CREATED);
            } else {
                return new ResponseEntity<>(result.get(), HttpStatus.BAD_REQUEST);
            }
        }
        return new ResponseEntity<>("Error desconocido", HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
*JSON para probar POST `/purchases`*:
{
  "id": "1",
  "userId": "1",
  "amount": 0,
  "purchaseItems": {
    "1": 2,
    "2": 1
  }
}
El `amount` pon 0, el servicio lo calcula solo: 2_120 + 1_60 = 300.

---

## CONSEJOS FINALES

1. *Orden de trabajo*: Haz primero User completo. Cuando funcione, copia la estructura para Purchase.
2. *Depuración*: Los `System.out.println` te ayudan a ver qué método se ejecuta.
3. *Errores comunes*: 
   - Si da 404: revisa `@RequestMapping("/apicurso")` + `@GetMapping("/users")`
   - Si da 500: falta `getUserModels()` en el main
   - Si no valida la ñ: usa `toLowerCase()` antes de `contains("ñ")`

¿Pruebas los endpoints y me dices si algún método te da error?

¿Quieres que te explique también cómo funciona el `Map<String, Integer>` de `purchaseItems` con un ejemplo?