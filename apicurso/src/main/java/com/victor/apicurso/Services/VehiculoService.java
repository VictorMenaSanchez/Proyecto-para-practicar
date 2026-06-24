package com.victor.apicurso.Services;

//import com.example.api.model.VehiculoModel;
import com.victor.apicurso.Models.VehiculoModel;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class VehiculoService {

    // Lista simulada en memoria
    private final List<VehiculoModel> inventario = new ArrayList<>();

    public VehiculoService() {
        // Añadimos uno por defecto para probar
        inventario.add(new VehiculoModel("Toyota", "Yaris", 2023, 4));
    }

    // Lógica para obtener todos
    public List<VehiculoModel> obtenerTodos() {
        return inventario;
    }

    // Lógica para guardar uno nuevo
    public VehiculoModel guardar(VehiculoModel vehiculoModel) {
        inventario.add(vehiculoModel);
        return vehiculoModel;
    }
}