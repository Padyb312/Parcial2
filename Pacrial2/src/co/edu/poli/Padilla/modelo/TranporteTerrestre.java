package co.edu.poli.Padilla.modelo;

public class TranporteTerrestre extends MediosDeTransporte {

	public TranporteTerrestre(String id, String maraca, String modelo, double capacidadDeCarga, Encargado encargado) {
		super(id, maraca, modelo, capacidadDeCarga, encargado);
		// TODO Auto-generated constructor stub
	}

	public String resumen() {
		return "";
	}

	public double calularCosto() {
		return 0.0;
	}
}
