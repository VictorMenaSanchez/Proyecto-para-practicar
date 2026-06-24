package com.victor.apicurso.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class HelloController {

@RequestMapping("/")
    public String Index(){
        return "Hello there!";
    }



    @RequestMapping("/hello")
    public String hello(@RequestParam(value = "name", defaultValue = "Curso espring") String name){
    //http://localhost:8080/hello?name= *NOMBRE*

        return String.format("Hola %s" , name);//%s añade un string

    }

}
