package com.juan.curso.springboot.webapp.springboot_curso_parte1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    /*
    El redirect hace un refresco de la pagina y reinicia la peticion, basicamente cambia la ruta y reinicia toda la solicitud y la pagina,
    el forward NO refresca la pagina, no cambia la ruta url y mantiene la peticion como estaba antes, SE mantiene la ruta actual.
     */

    @GetMapping({"", "/", "/home"}) //cualquiera de las tres rutas va a llegar a este controller
    public String home() {
        return "redirect:/details2";   //con la palabra redirect: redirigimos a otra ruta de nuestra API, a otro controlador
    }

    @GetMapping("/forward") //cualquiera de las tres rutas va a llegar a este controller
    public String home2() {
        return "forward:/list";
    }

}
