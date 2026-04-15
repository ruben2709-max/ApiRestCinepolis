package com.mx.ApiRestCinepolis.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.ApiRestCinepolis.model.Peliculas;
import com.mx.ApiRestCinepolis.service.PelisSevImp;

@RestController
@RequestMapping(path = "version/v1")
@CrossOrigin
public class PelisWebService {
	
	//Inyeccion de dependencias
		@Autowired
		PelisSevImp pelisSevImp;
		
		//Peticion para mostrar los registros de Clientes
		//Formar nuestra URL porque estamos utilizando el protocolo HTTP
		//URLServidorLocal/PathClase/PathMetodo
		//http://localhost:9000/version/v1/mostrar
		
		@GetMapping(path = "mostrar")
		public List<Peliculas>mostrar() {
			return pelisSevImp.mostrar();
		}
		
}
