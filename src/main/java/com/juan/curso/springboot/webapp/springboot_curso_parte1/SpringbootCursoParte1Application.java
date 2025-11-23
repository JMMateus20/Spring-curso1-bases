package com.juan.curso.springboot.webapp.springboot_curso_parte1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;

@SpringBootApplication
@PropertySources({
	@PropertySource(value = "classpath:values.properties", encoding = "UTF-8")  //para leer el nuevo archivo properties creado
})
public class SpringbootCursoParte1Application {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootCursoParte1Application.class, args);
	}

}
