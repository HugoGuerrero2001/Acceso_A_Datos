package dam.hibernate;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.Scanner;

public class App {
	
	private static final Scanner sc = new Scanner(System.in);
	
    public static void main(String[] args) {
        
    	Controlador c = new Controlador();
    int op;
    	
    do{
    		
    		System.out.println("");
    		System.out.println("1. Alta Alumno");
    		System.out.println("2. Buscar por ID");
    		System.out.println("3. Mostrar alumnos por precio");
    		System.out.println("4. Mostrar todos los alumnos");
    		System.out.println("5. Borrar por fecha de alta menor que (Formato YYYY-mm-dd)");
    		System.out.println("6. Actualizar por precio matrícula");
    		System.out.println("7. Actualizar por nombre de ciclo");
    		System.out.println("8. Salir");
    		System.out.println("");
    		
    		op = leerEntero("Introduzca la opción deseada: ");
    		
    		switch (op) {
    		case 1:
    			String nombre = leerString("Introduce el nombre: ");
    			int numEstudiante = leerEntero("Introduce el número de matricula: ");
    			double precioMatricula = leerDouble("Introduce el precio de la matrícula: ");
    			String nombreCiclo =leerString("Introduzca el nombre del ciclo");
    			String fecha = LocalDate.now().toString();
    			
    			
    			Alumno a = new Alumno(nombre,numEstudiante,precioMatricula,nombreCiclo,fecha);
    			
    			c.insertar(a);
    			
    			break;
    		case 2:
    			int id = leerEntero("Introduce el ID: ");
    			c.buscarPorID(id);
    			break;
    		case 3:
    			break;
    		case 4:
    			System.out.println("Listando todos los alumnos registrados...");
    			c.listarTodos();
    			break;
    		case 5:
    			System.out.println("Saliendo del sistema...");
    			c.cerrarEntity();
    		
    			break;
    		case 8:
    			System.out.println("Saliendo del programa...");
    			break;
    			
    		default:
    			System.out.println("Opción no válida, inténtelo de nuevo");
    			break;
    		}
    		
    	}while(op!=8);
    	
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
