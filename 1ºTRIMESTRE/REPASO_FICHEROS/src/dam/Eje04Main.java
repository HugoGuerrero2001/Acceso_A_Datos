package dam;

import java.util.*;
import java.io.*;

public class Eje04Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner (System.in);

		if (args.length == 0) {
			System.out.println("Pase un fichero por los argumentos");
			return;
		}

		String fichero = args[0];
		
		int opcion;
		
		cargar(fichero);
		
		do {
			
		
			System.out.println();
			System.out.println("************MENÚ INTERACTIVO****************");
			System.out.println("********************************************");
			System.out.println("1. Mostrar personas");
			System.out.println("2. Dar de alta");
			System.out.println("3. Buscar DNI");
			System.out.println("4. SALIR");
			System.out.println();
			System.out.println("Elija la opción deseada: ");
			
			opcion=sc.nextInt();
			sc.nextLine();
			
			switch(opcion) {
			case 1:
				mostrar();
				break;
			
			case 2:
				alta(fichero, sc);
				break;
				
			case 3: 
				System.out.println("Introduzca DNI");
				String dni=sc.nextLine();
				
				Modelo encontrado=buscarDni(dni);
				
				if(encontrado!=null) {
					System.out.println(encontrado);
				}else {
					System.out.println("No existe ninguna persona con ese DNI");
				}
				break;
				
			case 4: 
				System.out.println("Saliendo del programa...");
				break;
				
				
			default:
				System.out.println("Opción incorrecta");
				break;
				
			}
			
		}while(opcion!=4);
			
	


	}

	static ArrayList<Modelo> lista = new ArrayList<>();

	public static void cargar(String fichero) {
		

		try (BufferedReader br = new BufferedReader(new FileReader(fichero))) {

			String linea;

			while ((linea = br.readLine()) != null) {
				String[] datos = linea.split(";");

				int id = Integer.parseInt(datos[0]);
				String nombre = datos[1];
				String dni = datos[2];

				lista.add(new Modelo(id, nombre, dni)); // los meto en la lista (el ArrayList)

			}
			// size: comprueba cuantos hay
			System.out.println("Hay: " + lista.size() + " personas");

		} catch (FileNotFoundException e) {
			System.out.println("No existe el fichero: " + fichero);
		} catch (IOException e) {
			System.out.println("Error al leer " + e.getMessage());
		}
	}

	public static void mostrar() {

		if (lista.isEmpty()) {
			System.out.println("No hay personas");
			return;
		}

		for (Modelo m : lista) {
			System.out.println(m);
		}

	}
	
	public static void alta (String fichero, Scanner sc) {
		
		System.out.println("Introduzca id");
		int id=sc.nextInt();
		sc.nextLine();
		
		System.out.println("Introduzca nombre");
		String n=sc.nextLine();
		
		System.out.println("Introduzca dni");
		String dni=sc.nextLine();
		
		if(buscarDni(dni)!=null) {
			System.out.println("Ya hay una persona con ese DNI");
			return;
		}
		
		try(BufferedWriter bw=new BufferedWriter (new FileWriter (fichero, true))){
			bw.write(id + ";" + n + ";" + dni);
			bw.newLine();
		
			lista.add(new Modelo (id, n, dni));
			
			System.out.println("Alta: Modelo añadido correctamente!");
			
		}catch (IOException e) {
			System.out.println("Error al escribir " + e.getMessage());
		}
		
		
	}
	
	//se pone Modelo, porq devuelve una persona
	public static Modelo buscarDni(String dni) {
		for (Modelo m : lista) {
			if(m.getDni().equalsIgnoreCase(dni)) {
				return m;
			}
		}
		return null;
		
	}
}
