package com.mx.ApiRestCinepolis.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ApiRestCinepolis.dao.PeliculasDao;
import com.mx.ApiRestCinepolis.model.Peliculas;

@Service
public class PelisSevImp implements PelisServ {
	
	//Inyeccion de dependencias
	
	@Autowired
	PeliculasDao peliculasDao;
	@Transactional(readOnly = true)

	@Override
	public List<Peliculas> mostrar() {
		// TODO Auto-generated method stub
		List<Peliculas> registroTabla = peliculasDao.findAll();
		return registroTabla;
	}

	@Override
	public String guardar(Peliculas nombre) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Peliculas buscar(Integer idPeli) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean editar(Peliculas nombre) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean eliminar(Integer idPeli) {
		// TODO Auto-generated method stub
		return false;
	}

}
