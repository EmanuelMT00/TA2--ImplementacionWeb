package com.empresa.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "data_catalogo")
public class DataCatalogo {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "idDataCatalogo")
	private int idDataCatalogo;
	
	@Column(name = "descripcion")
	private String descripcion;
	
	@Column(name = "idCatalogo")
	private int idCatalogo;
	
	public int getIdDataCatalogo() {
		return idDataCatalogo;
	}
	
	public void setIdDataCatalogo(int idDataCatalogo) {
		this.idDataCatalogo = idDataCatalogo;
	}
	
	public String getDescripcion() {
		return descripcion;
	}
	
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	public int getIdCatalogo() {
		return idCatalogo;
	}
	
	public void setIdCatalogo(int idCatalogo) {
		this.idCatalogo = idCatalogo;
	}

}