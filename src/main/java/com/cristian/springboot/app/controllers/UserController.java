package com.cristian.springboot.app.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller // A través de la notación, indicamos que es una clase de tipo Controller que se encarga de retornar vistas html.
public class UserController {

    @GetMapping("/details")
    /*
    La clase Model permite que Spring inyecte una instancia de forma automática para
    pasar datos a la vista
    */
    public String details(Model model){
        model.addAttribute("title", "Hola Mundo Spring Boot");
        model.addAttribute("name", "Cristian");
        model.addAttribute("lastname", "Salazar");
        return "details"; // Retornamos el nombre del archivo que contiene la vista html.
    }
}