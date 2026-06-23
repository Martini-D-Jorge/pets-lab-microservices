package com.petslab.ventas_service;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("ventas")
public class TestController {

    @GetMapping("/test")
    public String test() {
        return "Ventas Service OK";
    }
    
}
