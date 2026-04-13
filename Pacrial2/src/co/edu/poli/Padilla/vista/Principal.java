package co.edu.poli.Padilla.vista;

import co.edu.poli.Padilla.modelo.MediosDeTransporte;
import co.edu.poli.Padilla.modelo.Camion;
import co.edu.poli.Padilla.modelo.Encargado;
import co.edu.poli.Padilla.servicios.ImplementacionOperacionCRUD;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		Encargado encargado = new Encargado("2026", "Juan", "10035464564");

		ImplementacionOperacionCRUD operaciones = new ImplementacionOperacionCRUD();

		Scanner teclado = new Scanner(System.in);

		int opcion;
		do {
			System.out.println("--------MENU-------");
			System.out.println("1. Crear camión");
			System.out.println("2. Listar todos los medios de transporte");
			System.out.println("3. Listar un medio de transporte específico");
			System.out.println("4. Modificar medio de transporte");
			System.out.println("5. Eliminar medio de transporte");
			System.out.println("6. Guardar en archivo (serializar)");
			System.out.println("7. Leer archivo (deserializar)");
			System.out.println("8. Salir");
			// Toma_la_opcion
			opcion = teclado.nextInt();
			switch (opcion) {
			case 1:
				// crear_Camion

				Camion tranposteBase = new Camion(null, null, null, 0.0, encargado, null);
				// Dato_solicitado#1

				System.out.println("Ingrese Codigo de tranporte (String)");
				tranposteBase.setId(teclado.next());

				// Dato_solicitado#2

				System.out.println("Ingrese Marca de tranporte (String)");
				tranposteBase.setMarca(teclado.next());

				// Dato_solicitado#3

				System.out.println("Ingrese Modelo de tranporte (String)");
				tranposteBase.setModelo(teclado.next());

				// Dato_solicitado#4

				System.out.println("Ingrese Capacidad de carga del tranporte (double)");
				tranposteBase.setCapacidadDeCarga(teclado.nextDouble());

				// Dato_solicitado#4

				System.out.println("Ingrese tipode mercancia del tranporte (String)");
				tranposteBase.setMercancia(teclado.next());
				System.out.println(operaciones.crear(tranposteBase));

				break;

			case 2:// MostarTodos

				MediosDeTransporte[] transportes2 = operaciones.leerTodos();
				for (int i = 0; i < transportes2.length; i++) {
					System.out.println("Indice = " + i + " " + transportes2[i]);
				}

				break;

			case 3:// MostrarUno
				System.out.println("Ingrese Codigo de Camion a mostrar (String)");
				System.out.println(operaciones.leeruno(teclado.next()));

				break;

			case 4:// ModificarCamion

				System.out.println("Ingrese Codigo de Camion (String)");
				String codigo = teclado.next();

				Camion camionBase2 = (Camion) operaciones.leeruno(codigo);
				if (camionBase2 != null) {
					// Dato_solicitado#1

					System.out.println("Ingrese Codigo de tranporte (String)");
					camionBase2.setId(teclado.next());

					// Dato_solicitado#2

					System.out.println("Ingrese Marca de tranporte (String)");
					camionBase2.setMarca(teclado.next());

					// Dato_solicitado#3

					System.out.println("Ingrese Modelo de tranporte (String)");
					camionBase2.setModelo(teclado.next());

					// Dato_solicitado#4

					System.out.println("Ingrese Capacidad de carga del tranporte (double)");
					camionBase2.setCapacidadDeCarga(teclado.nextDouble());

					// Dato_solicitado#4

					System.out.println("Ingrese tipo de mercancia del tranporte (String)");
					camionBase2.setMercancia(teclado.next());
					System.out.println(operaciones.crear(camionBase2));
					break;
				} else {
					System.out.println(operaciones.modificar(codigo, null));
					break;
				}

			case 5:// EliminarTraje
				System.out.println("Ingrese Codigo de Camion a eliminar (String)");
				System.out.println(operaciones.eliminar(teclado.next()));
				break;
			case 6:// Serializar
				String patch = "";
				String name = "Transportes";
				MediosDeTransporte[] transportes = operaciones.leerTodos();
				System.out.println(operaciones.serializar(transportes, patch, name));
				break;
			case 7:// Deserializar
				String patch2 = "";
				String name2 = "Transportes";
				MediosDeTransporte[] trajes0 = operaciones.deserializar(patch2, name2);
				for (int i = 0; i < trajes0.length; i++) {
					operaciones.crear(trajes0[i]);
				}
				System.out.println("Deserializado");
				break;
			case 8:// Salir
				System.out.println("Saliendo");
				break;
			default:
				System.out.println("Opcion invalida");
			}

		} while (opcion != 8);

	}

}
