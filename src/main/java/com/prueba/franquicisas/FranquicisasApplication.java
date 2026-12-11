package com.prueba.franquicisas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
/** Punto de entrada de la aplicación API de franquicias. */
public class FranquicisasApplication {

	/**
	 * Inicia el contexto de Spring Boot y el servidor de la API.
	 *
	 * @param args argumentos recibidos al ejecutar la aplicación
	 */
	public static void main(String[] args) {
		SpringApplication.run(FranquicisasApplication.class, args);
	}

}
