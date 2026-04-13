package co.edu.poli.Padilla.modelo;

import java.io.Serializable;

public class MediosDeTransporte implements Serializable{

	public String id;
	public String marca;
	public String modelo;
	public double capacidadDeCarga;
	public Encargado encargado;

	public MediosDeTransporte(String id, String maraca, String modelo, double capacidadDeCarga, Encargado encargado) {
		super();
		this.id = id;
		this.marca = maraca;
		this.modelo = modelo;
		this.capacidadDeCarga = capacidadDeCarga;
		this.encargado = encargado;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String maraca) {
		this.marca = maraca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public double getCapacidadDeCarga() {
		return capacidadDeCarga;
	}

	public void setCapacidadDeCarga(double capacidadDeCarga) {
		this.capacidadDeCarga = capacidadDeCarga;
	}

	public Encargado getEncargado() {
		return encargado;
	}

	public void setEncargado(Encargado encargado) {
		this.encargado = encargado;
	}

	

}
