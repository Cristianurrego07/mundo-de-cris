package com.MUNDO.DE.CRISTIAN.MUNDO.DE.CRISTIAN.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;


@RestController

public class mundo_de_cris_controller {

    @GetMapping("/holacris")
    public String holacris() {
        return "BIENVENIDO AL MUNDO DE CRIS";
    
    }
    
}
