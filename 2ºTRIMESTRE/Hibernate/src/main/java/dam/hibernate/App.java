package dam.hibernate;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.Scanner;

public class App {
	
	private static final Scanner sc = new Scanner(System.in);
	
    public static void main(String[] args) {
        
    	Controlador c = new Controlador();
    	boolean salir = false;
    	
    	while (!salir) {
    		
    		System.out.println("");
    		System.out.println("1. Alta Alumno");
    		System.out.println("2. Buscar por ID");
    		System.out.println("");
    		System.out.println("");
    		System.out.println("5. Salir");
    		System.out.println("");
    		
    		int opcion = leerEntero("Introduce una opcion: ");
    		
    		switch (opcion) {
    		case 1:
    			String nombre = leerString("Introduce el nombre: ");
    			int numEstudiante = leerEntero("Introduce la matricula: ");
    			double precioMatricula = leerDouble("Introduce el precio: ");
    			
    			Alumno a = new Alumno(nombre,numEstudiante,precioMatricula);
    			
    			c.insertar(a);
    			
    			break;
    		case 2:
    			int id = leerEntero("Introduce el ID: ");
    			c.buscarPorID(id);
    			break;
    		case 3:
    			break;
    		case 4:
    			break;
    		case 5:
    			System.out.println("Saliendo del sistema...");
    			c.cerrarEntity();
    			salir = true;
    			break;
    		default:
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
