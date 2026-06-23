package com.petslab.auth_service;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
@RequestMapping("/auth")
public class TestController {

    @GetMapping("test")
    public String test() {
        return "Auth Service OK";
    }
    
    
}
