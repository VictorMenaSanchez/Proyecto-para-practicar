package com.victor.apicurso.Services;


import com.victor.apicurso.ApicursoApplication;
import com.victor.apicurso.Models.PurchaseModel;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PurchaseService {


    public List<PurchaseModel> findAll(){

        System.out.println("Cogiendo todos los datos de compras...");

        return ApicursoApplication.purchaseModels;

    }

    public Optional<PurchaseModel> FindPurchaseById(String id){

        System.out.println("Funcion del servicio, encuentra por id.");

        Optional<PurchaseModel> result = Optional.empty();

        for (PurchaseModel purchaseModel : ApicursoApplication.purchaseModels){

            if (purchaseModel.getId().equals(id)){
                System.out.println("Producto encontrado");
                result = Optional.of(purchaseModel);
            }

        }
        return result;
    }
/// Optional sólo para buscar productos por id!!!!!
    public boolean updatePurchase(String id, PurchaseModel setPurchase){

        System.out.println("Crear nueva compra");

        boolean result = false;

        Optional<PurchaseModel> actualizarCompra = this.FindPurchaseById(id);


            if (actualizarCompra.isPresent()){
                System.out.println("Compra encontrada.");
                System.out.println("intentando actualizar...");
                actualizarCompra.get().setId(setPurchase.getId());
                actualizarCompra.get().setUserId(setPurchase.getUserId());
                actualizarCompra.get().setAmount(setPurchase.getAmount());
                actualizarCompra.get().setPurchaseItem(setPurchase.getPurchaseItem());

                result = true;
            }


        return result;
    }

    public boolean deletePurchase(String id){

        System.out.println("Borrar una compra");

        boolean result = false;

        Optional<PurchaseModel> purchaseToDelete = this.FindPurchaseById(id);

        if (purchaseToDelete.isPresent()){

            System.out.println("Compra encontrada");
            System.out.println("Intentando borrar compra...");
            ApicursoApplication.purchaseModels.remove(purchaseToDelete.get());

            result = true;

        }

        return result;

    }


}





















