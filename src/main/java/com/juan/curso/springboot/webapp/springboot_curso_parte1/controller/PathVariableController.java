package com.juan.curso.springboot.webapp.springboot_curso_parte1.controller;

import com.juan.curso.springboot.webapp.springboot_curso_parte1.dto.ParamDTO;
import com.juan.curso.springboot.webapp.springboot_curso_parte1.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/var")
public class PathVariableController {

    @Value("${config.username}")  //value es para traer valores del aplication.properties
    private String username;

    @Value("${config.message}")
    private String message;

    @Value("${config.listOfValues}")
    private String[] listOfValues;

    /*
    Lenguaje de variables en Java, tomamos el valor literal de la variable
    config.listOfValues, que es un texto, y lo manejamos como si fuera un string normal,
    por eso podemos utilizar el metodo split para convertirlo a un arreglo separandolo
    por medio de un caracter
     */
    @Value("#{ '${config.listOfValues}'.split(',') }")
    private List<String> valueList;

    //tambien podemos leer propiedades en JSON del properties
    @Value("#{${config.json}}")
    private Map<String, Object> json;

    //tambien podemos capturar propiedades individualmente del json del properties
    @Value("#{${config.json}.price}")
    private Integer price;


    //tambien podemos leer configuraciones del properties usando la clase Environment
    @Autowired
    private Environment environment;

    @GetMapping("/baz/{message}")
    public ParamDTO baz(@PathVariable String message){
        ParamDTO dto = new ParamDTO();
        dto.setMessage(message);
        return dto;
    }

    @GetMapping("/mix/{producto}/{id}")
    public Map<String, Object> mixPathVariable(@PathVariable String producto, @PathVariable Long id) {
        Map<String, Object> map = new HashMap<>();
        map.put("producto", producto);
        map.put("id", id);
        return map;
    }

    @PostMapping("/create")
    public User create(@RequestBody User user) {

        return user;
    }

    @GetMapping("/values")
    public Map<String, Object> values() {
        Map<String, Object> map = new HashMap<>();
        map.put("username", username);
        map.put("message", message);
        map.put("listOfValues", listOfValues);
        map.put("valueList", valueList);
        map.put("json", json);
        map.put("price", price);
        //otra forma de leer configuraciones del archivo properties
        map.put("message2", environment.getProperty("config.message"));
        return map;
    }
}
