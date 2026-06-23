package com.petslab.inventario_service;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
@RequestMapping("/inventario")
public class TestController {

   @GetMapping("/test")
    public String test() {
        return "Inventario Service OK";
    }
    
}
