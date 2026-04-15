package com.mx.ApiRestCinepolis.service;

import java.util.List;

import com.mx.ApiRestCinepolis.model.Peliculas;

public interface PelisServ {
	
public List <Peliculas> mostrar();
	
	public String guardar(Peliculas nombre);
	
	public Peliculas buscar(Integer idPeli);
	
	public boolean editar(Peliculas nombre);
	
	public boolean eliminar(Integer idPeli);

}
