package com.juan.curso.springboot.webapp.springboot_curso_parte1.controller;

import com.juan.curso.springboot.webapp.springboot_curso_parte1.dto.ResponseDTO;
import com.juan.curso.springboot.webapp.springboot_curso_parte1.model.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class UserRestController {

    @GetMapping("/rest")
    //@RequestMapping(path = "/rest", method = RequestMethod.GET) otra forma de definir un controlador
    public ResponseEntity<?> rest() {
        Map<String, Object> result = new HashMap<>();
        result.put("message", "Hello World");
        return new ResponseEntity<>(result, HttpStatus.OK);  //@RestController es para trabajar con JSON por defecto.
    }

    @GetMapping("/rest2")
    public ResponseEntity<?> rest2() {
        ResponseDTO dto = new ResponseDTO("Spring", new User("John", "Doe"));   //dto es para facilitar la entrega de datos
        return new ResponseEntity<>(dto, HttpStatus.OK);

    }

    @GetMapping("/list")
    public List<User> list() {
        User user1 = new User("Juan", "Mateus");
        User user2 = new User("Andres", "Guzman");
        User user3 = new User("John", "Doe");
        List<User> users = new ArrayList<>();
        users.add(user1);
        users.add(user2);
        users.add(user3);
        return users;
    }
}
