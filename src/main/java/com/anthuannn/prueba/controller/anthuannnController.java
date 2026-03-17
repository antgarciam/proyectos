package com.anthuannn.prueba.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class anthuannnController {
    @GetMapping("/hola")
    public String anthuannn() {
        return "HOLAAAAAAAAAAAAAAAAAAAAA";
    }
    

}
