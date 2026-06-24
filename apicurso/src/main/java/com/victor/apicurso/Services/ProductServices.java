package com.victor.apicurso.Services;

import com.victor.apicurso.ApicursoApplication;
import com.victor.apicurso.Models.ProductModel;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductServices {

    public List<ProductModel> findAll(){

        System.out.println("Metodo encuentratodo en servicios");

        return ApicursoApplication.productModels; //Trabaja la persistencia

    }


    public Optional<ProductModel> FindById(String id){

        System.out.println("Funcion del servicio, encuentra por id");

        Optional<ProductModel> result = Optional.empty();//devuelve una caja vacía, pero no es un null como tal

        for (ProductModel productModel: ApicursoApplication.productModels){
            if (productModel.getId().equals(id)){
                System.out.println("Producto encontrao");
                result = Optional.of(productModel);
            }
        }
        return result;
    }

    public Optional<ProductModel> updateProduct(String id, ProductModel seteaProduct){

        System.out.println("Crear nuevo cosa");

        Optional<ProductModel> result = Optional.empty();

        for (ProductModel productModel : ApicursoApplication.productModels){
            if(productModel.getId().equals(id)){
                System.out.println("Producto encontrao");
                System.out.println("Intentando actualizar");
                productModel.setDesc(seteaProduct.getDesc());
                productModel.setPrice(seteaProduct.getPrice());
                result = Optional.of(productModel);
            }
        }
        return result;
    }

    public boolean deleteProduct(String id){

        System.out.println("Borrar producto");

        boolean result = false;

        Optional<ProductModel>  productToDelete = this.FindById(id);

            if (productToDelete.isPresent()){//Para evitar nulls
                System.out.println("Producto encontrdado.");
                System.out.println("Intentando borrar...");
                ApicursoApplication.productModels.remove(productToDelete.get());

                result = true;
            }

        return result;
    }


}

























