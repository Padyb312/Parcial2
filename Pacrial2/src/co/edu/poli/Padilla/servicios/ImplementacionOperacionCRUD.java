package co.edu.poli.Padilla.servicios;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import co.edu.poli.Padilla.modelo.MediosDeTransporte;

public class ImplementacionOperacionCRUD implements OperacionesCRUD, OperacionArchivo {

	private MediosDeTransporte[] transportes = new MediosDeTransporte[2];

	private int contador = 0;

	@Override
	public String crear(MediosDeTransporte objeto) {

		if (contador == transportes.length) {

			MediosDeTransporte[] newtransportes = new MediosDeTransporte[transportes.length * 2];
			for (int i = 0; i < transportes.length; i++) {
				newtransportes[i] = transportes[i];
			}
			transportes = newtransportes;
		}

		for (int i = 0; i < transportes.length; i++) {
			if (transportes[i] == null) {
				transportes[i] = objeto;
				contador++;
				return "Trasnporte creado Creado";
			}
		}

		return null;
	}

	@Override
	public MediosDeTransporte leeruno(String numero_traje) {

		for (int i = 0; i < transportes.length; i++) {
			if (transportes[i] != null && transportes[i].getId().equals(numero_traje)) {
				return transportes[i];
			}
		}
		return null;
	}

	@Override
	public MediosDeTransporte[] leerTodos() {
		return transportes;
	}

	@Override
	public String modificar(String id, MediosDeTransporte objeto) {
		if (leeruno(id) != null) {
			eliminar(id);
			crear(objeto);
			return "Trasnporte modificado";
		}
		return "Trasnporte no encontrado";
	}

	@Override
	public MediosDeTransporte eliminar(String id) {
		if (leeruno(id) != null) {
			for (int i = 0; i < transportes.length; i++) {
				if (transportes[i] != null && transportes[i].getId().equals(id)) {
					MediosDeTransporte eliminado = transportes[i];
					transportes[i] = null;
					--contador;
					return eliminado;
				}
			}
		}
		return null;
	}

	@Override
	public String serializar(MediosDeTransporte[] obj, String path, String name) {
		try {
			FileOutputStream fos = new FileOutputStream(path + name);
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			oos.writeObject(obj);
			oos.close();
			fos.close();
			return "File create!!";
		} catch (IOException ioe) {
			return "Error file " + ioe.getMessage();
		}
	}

	@Override
	public MediosDeTransporte[] deserializar(String path, String name) {
		MediosDeTransporte[] a = null;
		try {
			FileInputStream fis = new FileInputStream(path + name);
			ObjectInputStream ois = new ObjectInputStream(fis);
			a = (MediosDeTransporte[]) ois.readObject();
			ois.close();
			fis.close();
		} catch (IOException ioe) {
			System.err.println(ioe.getMessage());
		} catch (ClassNotFoundException c) {
			System.err.println(c.getMessage());
		}
		return a;
	}
}