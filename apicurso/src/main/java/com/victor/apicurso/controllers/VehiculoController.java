package com.victor.apicurso.controllers;

import com.victor.apicurso.Models.VehiculoModel;
import com.victor.apicurso.Services.VehiculoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehiculos") // URL base: http://localhost:8080/api/vehiculos
public class VehiculoController {

    private final VehiculoService vehiculoService;

    // Inyectamos el servicio mediante el constructor
    public VehiculoController(VehiculoService vehiculoService) {
        this.vehiculoService = vehiculoService;
    }

    // 1. GET: Para leer/obtener todos los vehículos
    @GetMapping
    public List<VehiculoModel> listarVehiculos() {
        return vehiculoService.obtenerTodos();
    }

    // 2. POST: Para recibir un JSON y crear un nuevo vehículo
    @PostMapping
    public VehiculoModel crearVehiculo(@RequestBody VehiculoModel vehiculoModel) {
        return vehiculoService.guardar(vehiculoModel);
    }
}