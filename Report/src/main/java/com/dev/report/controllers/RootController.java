package com.dev.report.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RootController {
    @GetMapping(value = "/")
    public String root() {
        System.out.println("Hello World! API JasperReport is Available.");
        return "Hello World! API JasperReport is Available.";
    }

}
