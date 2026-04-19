package com.banco.bankapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BankapiApplication {

	// Manejar la excepcion de "nombre de usuario ya ocupado", en el "GlobalExceptionHandler"
	public static void main(String[] args) {
		SpringApplication.run(BankapiApplication.class, args);
	}

}
