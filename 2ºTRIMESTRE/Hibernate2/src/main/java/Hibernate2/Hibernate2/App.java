package Hibernate2.Hibernate2;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.Scanner;

public class App {

	private static final Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {

		Controlador c = new Controlador();
		boolean salir = false;

		while (!salir) {

			System.out.println();
			System.out.println("1. Alta Usuario");
			System.out.println("2. Mostrar Usuarios");
			System.out.println("3. x");
			System.out.println("4. x");
			System.out.println("5. x");
			System.out.println("6. x");
			System.out.println("7. Salir");
			System.out.println();

			int opcion = leerEntero("Introduce una opcion: ");

			switch (opcion) {
			case 1: {
				
				String email = leerString("Introduce el email");
				String password = leerString("Introduce la password");
				String nombreCompleto = leerString("Introduce el nombre completo");
				String direccion = leerString("Introduce la direccion");
				
				c.insertar(email, password, nombreCompleto, direccion);
				break;
			}
			case 2: {
				c.listarUsuarios();
				break;
			}
			case 3: {
				break;
			}
			case 4: {
				break;
			}
			case 5: {
				break;
			}
			case 6: {
				break;
			}
			case 7: {
				System.out.println("Saliendo del sistema...");
				c.cerrarEntity();
				salir = true;
				break;
			}
			default:
				System.out.println("La opcion debe estar entre 1-7");
				break;
			}
		}

	}
	

	public static String leerString(String mensaje) {

		while (true) {
			System.out.println(mensaje);

			String texto = sc.nextLine().trim();

			if (texto.isBlank()) {
				System.out.println("El cambo no debe estar vacio");
				continue;
			}
			return texto;
		}
	}

	public static int leerEntero(String mensaje) {

		while (true) {
			System.out.println(mensaje);

			try {
				return Integer.parseInt(sc.nextLine().trim());
			} catch (NumberFormatException e) {
				System.out.println("Debes introducir un numero valido");
			}
		}
	}

	public static Long leerLong(String mensaje) {

		while (true) {
			System.out.println(mensaje);

			try {
				return Long.parseLong(sc.nextLine().trim());
			} catch (NumberFormatException e) {
				System.out.println("Debes introducir un numero valido");
			}
		}
	}

	public static double leerDouble(String mensaje) {

		while (true) {
			System.out.println(mensaje);

			try {
				double importe = Double.parseDouble(sc.nextLine().trim());

				if (importe <= 0) {
					System.out.println("El importe debe ser mayor que 0");
					continue;
				}
				return importe;

			} catch (NumberFormatException e) {
				System.out.println("Debes introducir un numero valido (10.99 ej)");
			}
		}
	}

	public static LocalDate leerDate(String mensaje) {

		while (true) {
			System.out.println(mensaje);

			try {
				return LocalDate.parse(sc.nextLine().trim());
			} catch (DateTimeException e) {
				System.out.println("Debes introducir una fecha valida (yyyy-MM-dd)");
			}
		}
	}
}
