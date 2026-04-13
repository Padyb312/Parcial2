package co.edu.poli.Padilla.modelo;

public class Camion extends MediosDeTransporte {

	public String mercancia;

	public Camion(String id, String maraca, String modelo, double capacidadDeCarga, Encargado encargado,
			String mercancia) {
		super(id, maraca, modelo, capacidadDeCarga, encargado);
		this.mercancia = mercancia;
	}

	public String getMercancia() {
		return mercancia;
	}

	public void setMercancia(String mercancia) {
		this.mercancia = mercancia;
	}

	@Override
	public String toString() {
		return "Camion [mercancia=" + mercancia + ", id=" + id + ", marca=" + marca + ", modelo=" + modelo
				+ ", capacidadDeCarga=" + capacidadDeCarga + ", encargado=" + encargado + "]";
	}

	

}
