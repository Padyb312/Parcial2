package co.edu.poli.Padilla.servicios;

import co.edu.poli.Padilla.modelo.MediosDeTransporte;

public interface OperacionArchivo {

	public String serializar(MediosDeTransporte[] transporte, String path, String name);

	public MediosDeTransporte[] deserializar(String path, String name);
}
