package dam;

import java.util.*;
import java.time.*;
import java.io.*;
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		Controladora c=new Controladora();
		
		System.out.println("Introduzca la ruta del fichero");
		String fichero=leerString(sc);

		c.cargar(fichero);
		
		int op;
		do {
			
			System.out.println();
			System.out.println("*********************");
			System.out.println("         MENÚ        ");
			System.out.println("*********************");
			System.out.println("1. Dar de alta alumno");
			System.out.println("2. Buscar alumno por DNI");
			System.out.println("3. Mostrar todos");
			System.out.println("4. Modificar nota");
			System.out.println("5. Dar de baja un alumno");
			System.out.println("6. Mostrar aprobados");
			System.out.println("7. Salir....");
			System.out.println();
			System.out.println("Elija la opción deseada: ");
			op=leerEntero(sc);
			
			switch(op) {
			case 1:
				System.out.println("Introduzca dni");
				String dni1=leerDni(sc);
				
				if(c.buscarDni(dni1)!=null) {
					System.out.println("Ya existe un alumno con ese DNI");
					break;
				}
				
				System.out.println("Introduzca un nombre");
				String nombre=leerString(sc);
				
				System.out.println("Introduzca una nota");
				Float nota=leerDecimal(sc);
				
				LocalDate hoy=LocalDate.now();
				
				c.alta(fichero,dni1,nombre,nota,hoy);
				
				break;
				
			case 2:
				System.out.println("Introduzca DNI a buscar: ");
				String dni2=leerDni(sc);
				
				Modelo encontrado=c.buscarPorDni(dni2);
				if(encontrado!=null) {
					System.out.println("Encontrado: ");
					System.out.println(encontrado);
				}else {
					System.out.println("No se ha encontrado ese DNI");
				}
				break;
				
			case 3:
				c.mostrar();
				break;
				
			case 4:
				System.out.println("Introduzca dni");
				String dni3=leerDni(sc);
				
				Modelo enc=c.buscarDni(dni3);
				if(enc!=null) {
					System.out.println("Encontrado: ");
					System.out.println(enc);
					
					System.out.println("Introduzca la nueva nota: ");
					Float nota2=leerDecimal(sc);
					
					c.modificar(fichero, nota2, dni3);
				}else {
					System.out.println("No se ha encontrado ese DNI");
				}
				break;
				
			case 5:
				System.out.println("Introduzca DNI del alumno a borrar");
				String dniElim=leerDni(sc);
				
				Modelo e=c.buscarDni(dniElim);
				if(e!=null) {
					System.out.println("Encontrado: " + e);
					c.borrar(fichero,dniElim);
				}else {
					System.out.println("No se ha encontrado ese DNI");
				}
				break;
				
			case 6:
				c.aprobados();
				break;
				
			case 7:
				System.out.println("Saliendo del programa... Hasta luego!");
				break;
				
			default:
				System.out.println("Opción incorrecta");
				break;
				
				
			}
			
		}while(op!=7);
	}
	

	
	public static String leerString(Scanner sc) {
		while(true) {
			String texto=sc.nextLine().trim();
			if(!texto.isEmpty()) {
				return texto;
			}
			System.out.println("Vacio, vuelva a escribirlo");
		}
	}
	
	public static int leerEntero(Scanner sc) {
		while(true) {
			try {
				return Integer.parseInt(sc.nextLine());
			}catch(NumberFormatException e) {
				System.out.println("Formato incorrecto: " + e.getMessage());
			}
		}
	}
	
	public static Float leerDecimal(Scanner sc) {
		while(true) {
			try {
				return Float.parseFloat(sc.nextLine());
			}catch(NumberFormatException e) {
				System.out.println("Formato incorrecto: " + e.getMessage());
			}
		}
	}
	
	public static String leerDni(Scanner sc) {
		while(true) {
			String dni=sc.nextLine().trim().toUpperCase();
			if(dni.matches("[0-9]{8}[A-Z]")) {
				return dni;
			}
		System.out.println("Incorrecto: Formato 8 números, 1 letra");
		}
	
	}

}
