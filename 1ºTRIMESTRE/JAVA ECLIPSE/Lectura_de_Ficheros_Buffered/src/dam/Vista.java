package dam;

import java.util.Scanner;

public class Vista {
	
	public void menu(String fichero){
		
		Scanner sc = new Scanner (System.in);
		boolean salir = false;
		
		Controladora c= new Controladora();
		
		while (!salir) {
			
			System.out.println();
			System.out.println("Introduzca la opción deseada: ");
			System.out.println("--------------------------------------");
			System.out.println("Menú de Lectura/Escritura de ficheros");
			System.out.println("Opción 1: Leer todo el fichero");
			System.out.println("Opción 2: Escribir al final del fichero");
			System.out.println("Opción 3: Salir");
			
			// Si lo que has pasado es un num...
			if(sc.hasNextInt()) {
				
				int opcion = sc.nextInt();
				sc.nextLine();
				
				if(opcion == 1) 
					c.leerFichero(fichero);
				
				else if (opcion == 2) {
					
					System.out.println("Escriba el texto a insertar");
					
					String linea = sc.nextLine();
					
					c.EscribirFichero(fichero,linea);
					
					System.out.println("Nueva linea: " + linea);
					
					//Liberar buffer
					sc.nextLine();
				}
				else if (opcion == 3) {
					salir=true;
					System.out.println("Saliendo...");
				
				}
				else 
				System.out.println("Opción incorrecta" + opcion);
				
				
			}else {
				System.out.println("Necesitas escribir un número entero");
				sc.nextLine();
			}
			
			//Limpia todo el buffer
			sc.next();
			
			
		}
		//HACER CON DO-WHILE
	
		
	}

}
