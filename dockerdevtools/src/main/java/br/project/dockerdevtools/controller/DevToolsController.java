package br.project.dockerdevtools.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DevToolsController {

    @GetMapping
    public String helloWorld(){
        return "Hello, Gabriel!";
    }
}
