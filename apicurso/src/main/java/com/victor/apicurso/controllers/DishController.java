package com.victor.apicurso.controllers;


import com.victor.apicurso.ApicursoApplication;
import com.victor.apicurso.Models.DishModel;
import org.springframework.web.bind.annotation.*;

import java.net.Socket;
import java.util.List;

@RestController

@RequestMapping("/apicurso")
public class DishController {

    /// Show all dishes
    @GetMapping("/dishes")
    //------------------------------------------------------ I M P O R T A N T E -----------------------------------------------------------
    @CrossOrigin(origins = "http://localhost:5173/") //Con esto indico que es una dirección de confianza, hay que hacerlo en todas las consultas
    public List<DishModel> getAllDishes(){

        System.out.println("All the avilable dishes are: ");

        return ApicursoApplication.dishModels;

    }

    /// Search dish by id
    @GetMapping("/dishes/{id}")
    public DishModel getDishById(
            @PathVariable String id
    ){
        System.out.println("Searching dish by id");

        System.out.println("Searching id: " + id);

        DishModel result = new DishModel();

        for (DishModel dish : ApicursoApplication.dishModels){
            if (dish.getId().equals(id)){
                System.out.println("Dish available!!");
                result = dish;
            }
        }
        return result;
    }


    /// Create a new dish

    @PostMapping("/dishes")
    public DishModel createDish(
            @RequestBody DishModel dishToCreate
    ){
        System.out.println("Create dish.");
        System.out.println("The id for the new dish is: " + dishToCreate.getId());
        System.out.println("The name of the new dish is: " + dishToCreate.getName());
        System.out.println("The price of the new dish is: " + dishToCreate.getPrice());

        ApicursoApplication.dishModels.add(dishToCreate);

        return dishToCreate;
    }

    /// Search dish by name
///  http://localhost:8080/apicurso/dishesCacahuete
    @GetMapping("/dishes{name}")
    public DishModel getDishByName(
            @PathVariable String name
    ){
        System.out.println("Searching dish by name");

        System.out.println("Searching name: " + name);

        DishModel result = new DishModel();

        for (DishModel dish : ApicursoApplication.dishModels){
            if (dish.getName().equals(name)){
                System.out.println("Dish available!!");
                result = dish;
            }
        }
        return result;
    }

    /// Delete a dish

    @DeleteMapping("/dishes/{id}")
    public DishModel deleteDish(
            @PathVariable String id
    ){
        System.out.println("This dish is freaking disgusting...");
        System.out.println("Let´s delete this dish with id: " + id);

        DishModel result = new DishModel();


        for(DishModel dish : ApicursoApplication.dishModels){
            if (dish.getId().equals(id)){
                System.out.println("Dish found!");
                result = dish;
            }
        }
        ApicursoApplication.dishModels.remove(result);
        return result;
    }

    /// FUll update a new dish

    @PutMapping("/dishes/{id}")
    public DishModel fullUpdate(
            @PathVariable String id,
            @RequestBody DishModel updatedDish
    ){
        System.out.println("Full update to the dish with id: " + id);

        DishModel result = null;

        for (DishModel dish : ApicursoApplication.dishModels){
            if (dish.getId().equals(id)){
                dish.setName(updatedDish.getName());
                dish.setPrice(updatedDish.getPrice());
                result = dish;

                System.out.println("Dish full updated correctly!!!!!");
            }
        }

        return result;

    }



}























