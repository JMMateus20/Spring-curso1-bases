package com.juan.curso.springboot.webapp.springboot_curso_parte1.controller;

import com.juan.curso.springboot.webapp.springboot_curso_parte1.dto.ParamDTO;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/params")
public class RequestParamsController {

    @GetMapping("/foo")
    public ParamDTO foo(@RequestParam(required = false, defaultValue = "Mensaje por defecto") String message) {
        ParamDTO dto = new ParamDTO();
        dto.setMessage(message);
        return dto;
    }

    @GetMapping("/bar")
    public Map<String, Object> bar(@RequestParam String text, @RequestParam Integer code){
        Map<String, Object> map = new HashMap<>();
        map.put("text", text);
        map.put("code", code);

        return map;
    }

    @GetMapping("/request")
    public Map<String, Object> request(HttpServletRequest request){ //obtener parametros a traves de la request
        Map<String, Object> map = new HashMap<>();
        map.put("text", request.getParameter("text")); //obtener el parametro de la url
        //por defecto, un parametro siempre será de tipo String, se debe hacer un cast
        map.put("code", Integer.parseInt(request.getParameter("code")));
        return map;
    }

}
