package com.juan.curso.springboot.webapp.springboot_curso_parte1.controller;

import com.juan.curso.springboot.webapp.springboot_curso_parte1.model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/*

Al trabajar con @Controller, los metodos retornan el nombre de una vista html que esta dentro
del servidor, como thymeleaf.

Si se usa thymeleaf, las vistas deben ir en resources - templates
 */
@Controller
public class UserController {



    @GetMapping("/details")
    public String details() {
        return "details";   //details es una vista de thymeleaf
    }

    @GetMapping("/details2")
    public String details2(Model model) { //model se usa para pasar datos del controller a la vista
        User user = new User("Andres", "Gomez", "andres@gmail.com");

        model.addAttribute("title", "Ola");
        model.addAttribute("user", user);
        return "details";
    }

    @GetMapping("/details3")
    public String details3(Map<String, Object> model) { //como model, map tambien se usa para pasar datos del controller a la vista
        model.put("title", "Ola");
        model.put("nombre", "Andres");
        model.put("apellido", "Gomez");
        return "details";
    }

    @GetMapping("/list")
    public String list(Map<String, Object> model) {

        model.put("title", "TABLAS EN THYMELEAF");
        return "list";

    }

    /*
    Un metodo anotado con @ModelAttribute puede retornar datos para enviarlos a todas las
    vistas de los metodos del controlador en donde está, por ejemplo, este metodo retornará
    un atributo llamado "users" que sera enviado siempre a las vistas de este controlador,
    por ejemplo, a la vista llamada "list", en el metodo list, es reutilizable.
     */
    @ModelAttribute("users")
    public List<User> getUsers() {
        User user1 = new User("Juan", "Mateus", "juan@gmail.com");
        User user2 = new User("Andres", "Guzman");
        User user3 = new User("John", "Doe");

        return Arrays.asList(user1, user2, user3);
    }
}
