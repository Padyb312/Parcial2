package co.edu.poli.Padilla.servicios;

import co.edu.poli.Padilla.modelo.MediosDeTransporte;

public interface OperacionesCRUD {

	public String crear(MediosDeTransporte objeto);

	public MediosDeTransporte leeruno(String id);

	public MediosDeTransporte[] leerTodos();

	public String modificar(String id, MediosDeTransporte objeto);

	public MediosDeTransporte eliminar(String id);
}
