package com.ejemplo.clase_demo.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class UnoController {

    //http://localhost:8080
    @GetMapping
    public String uno() {
        return "{'status':'200', 'message':'todo Ok!'}";
    }
}
