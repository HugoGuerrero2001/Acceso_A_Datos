package dam;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);

		if (args.length == 0) {
			System.out.println("Introduzca parámtros por argumentos");
			return;
		}

		String fichero = args[0];
	
		

		int op;

		do {

			System.out.println();
			System.out.println("******************");
			System.out.println("       MENÚ      ");
			System.out.println("******************");
			System.out.println("1. Insertar un registro");
			System.out.println("2. Mostrar todos los registros");
			System.out.println("3. Salir");
			System.out.println();
			System.out.println("Seleccione una opción: ");

			op = leerEntero(sc);

			switch (op) {
			case 1:
				System.out.println("Introduzca un ID");
				int id = leerEntero(sc);

				System.out.println("Introduzca un nombre");
				String nombre = leerString(sc);

				System.out.println("Introduzca DNI");
				String dni = leerDni(sc);

				insertar(fichero, id, nombre, dni);

				if(buscarDni(dni)){
					System.out.println("Ya hay una persona con ese DNI");
				}

				break;

			case 2:

				mostrar(fichero);
				break;

			case 3:
				System.out.println("Saliendo del programa...");
				break;

			default:
				System.out.println("Opción incorrecta");
				break;

			}

		} while (op != 3);
	}

	public static ArrayList<Modelo> lista = new ArrayList<>();

	public static Modelo buscarDni(String dni) {
		for (Modelo m : lista) {
			if (m.getDni().equalsIgnoreCase(dni)) {
				return m;
			}
		}
		return null;
	}

	public static String leerString(Scanner sc) {
		while (true) {
			String texto = sc.nextLine().trim();
			if (!texto.isEmpty()) {
				return texto;
			}

			System.out.println("Vacío, vuelve a intentarlo");
		}

	}

	public static int leerEntero(Scanner sc) {
		while (true) {
			try {
				return Integer.parseInt(sc.nextLine());
			} catch (NumberFormatException e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

	public static String leerDni(Scanner sc) {
		while (true) {
			String dni = sc.nextLine().trim().toUpperCase();

			if (dni.matches("[0-9]{8}[A-Z]")) {
				return dni;
			}
		}
	}

	public static void insertar(String fichero, int id, String nombre, String dni) {

		try (BufferedWriter bw = new BufferedWriter(new FileWriter(fichero, true))) {

			bw.write(id + "," + nombre + "," + dni);
			bw.newLine();

			lista.add(new Modelo(id, nombre, dni));

			System.out.println("Persona añadida correctamente");
		} catch (IOException e) {
			System.out.println("Error: " + e.getMessage());
		}

	}

	public static void mostrar(String fichero) {
		

		try (BufferedReader br = new BufferedReader(new FileReader(fichero))) {
			String linea;
			while ((linea = br.readLine()) != null) {
				System.out.println(linea);
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
