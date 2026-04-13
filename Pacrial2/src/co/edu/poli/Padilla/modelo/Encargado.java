package co.edu.poli.Padilla.modelo;

import java.io.Serializable;

public class Encargado implements Serializable{
	public String idEmpleado;
	public String nombre;
	public String licencia;

	public Encargado(String idEmpleado, String nombre, String licencia) {
		super();
		this.idEmpleado = idEmpleado;
		this.nombre = nombre;
		this.licencia = licencia;
	}

	public String getIdEmpleado() {
		return idEmpleado;
	}

	public void setIdEmpleado(String idEmpleado) {
		this.idEmpleado = idEmpleado;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getLicencia() {
		return licencia;
	}

	public void setLicencia(String licencia) {
		this.licencia = licencia;
	}

	@Override
	public String toString() {
		return "Encargado [idEmpleado=" + idEmpleado + ", nombre=" + nombre + ", licencia=" + licencia + "]";
	}

}
