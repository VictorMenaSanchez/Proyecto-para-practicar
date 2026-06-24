package com.victor.apicurso.controllers;

import com.victor.apicurso.ApicursoApplication;
import com.victor.apicurso.Models.ProductModel;
import com.victor.apicurso.Services.ProductServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;


@RestController
    @RequestMapping("/apicurso")
    public class ProductController{


        @Autowired
        ProductServices productServices;

        @GetMapping("/products")
        public ResponseEntity<List<ProductModel>> getProductos(){
            System.out.println("Metodo getProductos");

            return new ResponseEntity<>(
                    this.productServices.findAll(),
                    HttpStatus.OK
            );


        }

        @GetMapping("/products/{id}")
        public ResponseEntity<Object> getProductById(
                @PathVariable String id
        ){
            System.out.println("La id a buscar es: " + id);

            Optional<ProductModel> result = this.productServices.FindById(id);

            return new ResponseEntity<>(
                    result.isPresent() ? result.get() : "Producto no encontrao",
                    result.isPresent() ? HttpStatus.OK : HttpStatus.NOT_FOUND
            );
        }

        //Actualizar

    @PutMapping("/products/{id}")
public ResponseEntity<Object> createProduct(
        @PathVariable String id,
        @RequestBody ProductModel seteaProduct
    ){
        System.out.println("Se va a actualizar el producto con id: " + id);

        Optional<ProductModel> result = this.productServices.updateProduct(id, seteaProduct);

        return new ResponseEntity<>(
                result.isPresent() ? result.get() : "Producto no encontrao",
                result.isPresent() ? HttpStatus.OK : HttpStatus.NOT_FOUND
        );

    }
        //Borrar


    @DeleteMapping("/products/{id}")
    public ResponseEntity<Object> deleteProduct(
            @PathVariable String id
    ){

        System.out.println("Delete product");

        System.out.println("El producto que se va a borrar es: " + id);

        Optional<ProductModel> productToDelete = this.productServices.FindById(id);

        boolean productWasDeletd = this.productServices.deleteProduct(id);

        return new ResponseEntity<>(
                productWasDeletd ? productToDelete.get() : "Producto no encontrado",
                productWasDeletd ? HttpStatus.OK : HttpStatus.NOT_FOUND
        );


    }

}


