package dam;

import java.util.Scanner;

public class Vista {
	
	// Constantes
	private static final String SEPARADOR = ";"; 
	private static final String VALIDA_DNI="[0-9]{8}[A-Z]{1}";
	
	public void menuInteractivo(String fichero) {
		
Scanner sc=new Scanner (System.in);
		
		Boolean salir=false;
		Controladora c=new Controladora();
		
		
		//Modelo de datos
		Modelo m=new Modelo();
		
		//Se cargan 
		c.leerFichero(fichero, m);
		
		while(!salir) {
			
			System.out.println("************");
			System.out.println("Menu de lectura y escritura de ficheros Modelo");
			System.out.println("************");
			System.out.println("1.Leer el fichero ");
			System.out.println("2.Escribir en el fichero ");
			System.out.println("3.Buscar el nombre a traves del DNI ");
			System.out.println("0.Salir ");
			System.out.println("");
			System.out.println("Introduzca la opcion deaseada: ");
			
			//Si lo que han pasado es un numero
			if(sc.hasNextInt()) {
				
				int op=sc.nextInt();
				//Liberar el buffer
				sc.nextLine();
				
				if(op == 1) 
					m.escribirModelo();
					
				
				else if(op == 2) {
					
					System.out.println("Dame el ID: ");
					int id=sc.nextInt();				
					m.setId(id);
					sc.nextLine();
					
					System.out.println("Dame el nombre: ");
					String nombre=sc.nextLine();
					m.setNombre(nombre);
					sc.nextLine();
					
					System.out.println("Dame el dni, Formato 8 digitos y 1 Letra Mayuscula: ");
					String dni=sc.nextLine();
					
					if(!validaDNI(dni)) {
						System.out.println("Error formato DNI.");
						continue;
					}
					
					
					//Comrobar que el DNI no este repetido
					
					
	
					String cadena= id+SEPARADOR+nombre+SEPARADOR+dni;
					//Añadir al fichero
					c.EscribirFichero(fichero, cadena);
					
					//Añadir al ArrayList
					m.insertaRegistro(id, nombre, dni);
					
				
				}else if(op == 3) {
					System.out.println("Introduzca el DNI a buscar: ");
					String dni=sc.nextLine();
					sc.nextLine();
					
					
					
					//-->COMPROBAR ID HACER,m.buscarDni(dni);
					
				}else if(op == 0) { 
					System.out.println("Saliendo.....");
					salir = true;
				}else {System.out.println("opcion incorrecta: "+op);
					
				}
				
			}else {
				System.out.println("Error valor no valido ");
				//Liberar todo el buffer
				sc.nextLine();
			}
			
			
			
		}
		

		sc.close();
	}
	
	
	private boolean validaDNI(String dni) {
		if(dni.matches(VALIDA_DNI)){
			return true;
		}else {
			return false;
		}
		
		
	}

	
}
