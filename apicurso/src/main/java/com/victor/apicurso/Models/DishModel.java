package com.victor.apicurso.Models;

public class DishModel {

    /*
    * Propiedades del recurso:
    * id tipo string.
    * name tipo string.
    * price tipo float.
    * Generar el código de API necesario en el controlador para responder a las siguientes peticiones
    * Obtener el listado de platos. OK
    * Obtener un plato en base a su id. OK
    * Obtener un plato en base a su nombre. OK
    * Actualizar un plato (actualización completa). OK
    * Borrar un plato. OK
    * Crear una lista estática para simular la capa de persistencia. OK
    * */

    private String id;

    private String name;

    private float price;

    public DishModel() {
    }

    public DishModel(String id, String name, float price) {
        this.id = id;
        this.name = name;
        this.price = price;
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

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }
}

