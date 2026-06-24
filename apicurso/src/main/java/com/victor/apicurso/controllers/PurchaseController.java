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
    public ResponseEntity<List<PurchaseModel>> getPurchases(){

        System.out.println("Método getPurchases");

        return new ResponseEntity<>(
                this.purchaseService.findAll(),
                HttpStatus.OK
        );

    }

    @GetMapping("/purchases/{id}")
    public ResponseEntity<Object> getPurchaseById(
            @PathVariable String id
    ){
        System.out.println("La compra a buscar es: " + id);

        Optional<PurchaseModel> result = this.purchaseService.FindPurchaseById(id);

        return new ResponseEntity<>(
          result.isPresent() ? result.get() : "Compra no encontrada",
          result.isPresent() ? HttpStatus.OK : HttpStatus.NOT_FOUND
        );
    }

    @PutMapping("/purchases/{id}")
    public ResponseEntity<Object> createPurchase(
            @PathVariable String id,
            @RequestBody PurchaseModel setPurchase
    ){
        System.out.println("Se va a actualizar la compra con id: " + id);

        boolean purchaseActualizada = this.purchaseService.updatePurchase(id, setPurchase);

        return new ResponseEntity<>(
                purchaseActualizada ? "sisisisisi " : "Compra no encontrada",
                purchaseActualizada ? HttpStatus.OK : HttpStatus.NOT_FOUND
        );

    }


    @DeleteMapping("/purchases/{id}")
    public ResponseEntity<Object> deletePurchase(
            @PathVariable String id
    ){
        System.out.println("delete pruchase ");
        System.out.println("La comrpa que se va a borrar es la: " + id);

        Optional<PurchaseModel> purchaseToDelete = this.purchaseService.FindPurchaseById(id);

        boolean purchaseWasDeleted = this.purchaseService.deletePurchase(id);

        return new ResponseEntity<>(
          purchaseWasDeleted ? purchaseToDelete.get() : "Compra no encontrada",
                purchaseWasDeleted ? HttpStatus.OK : HttpStatus.NOT_FOUND
        );
    }


}











