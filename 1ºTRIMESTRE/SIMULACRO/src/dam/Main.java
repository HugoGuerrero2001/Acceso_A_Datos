package dam;

import java.util.*;
import java.time.*;
import java.io.*;
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		
		Controladora c=new Controladora();
		
		if(args.length==0) {
			System.out.println("Introduzca el nombre del fichero en los argumentos");
			return;
		}
		
		String fichero=args[0];
		
		c.cargar(fichero);
		
		int op;
		
		do {
			
			System.out.println();
			System.out.println("MENÚ INTERACTIVO");
			System.out.println("****************");
			System.out.println("1. Insertar nuevo producto");
			System.out.println("2. Mostrar productos por id");
			System.out.println("3. Mostrar todos los productos");
			System.out.println("4. Salir");
			System.out.println();
			System.out.println("Elija una opción: ");
			
			
			op=leerEntero(sc);
			
			switch(op) {
			case 1:
				System.out.println("Introduzca id");
				int id=leerEntero(sc);
				
				if(c.mostrarPorId(id)!=null) {
					System.out.println("Ya existe un producto con ese ID");
					break;
				}
				
				System.out.println("Introduzca el nombre del producto");
				String nombre=sc.nextLine();
				
				System.out.println("Introduzca el stock");
				int stock=leerEntero(sc);
				
				System.out.println("Introduzca el precio");
				float precio=leerDecimal(sc);
				
				c.insertar(fichero,id,nombre,stock,precio);
				break;
				
			case 2:
				System.out.println("Introduzca un ID a buscar");
				int id2=leerEntero(sc);
				
				Producto encontrado=c.mostrarPorId(id2);
				
				if(encontrado!=null) {
					System.out.println(encontrado);
				}else {
					System.out.println("No existe ese ID");
				}
				
				break;
				
			case 3:
				c.mostrar();
				break;
				
			case 4: 
				System.out.println("Saliendo del programa...");
				break;
				
			default:
				System.out.println("Opción incorrecta");
				break;
			}
			
		}while(op!=4);
	}
	
	
	
	public static float leerDecimal(Scanner sc) {
		while(true) {
			try {
				return Float.parseFloat(sc.nextLine());
			}catch(NumberFormatException e) {
				System.out.println("Dato incorrecto, escriba un decimal");
			}
		}
	}
	
	public static int leerEntero (Scanner sc) {
		while(true) {
			try {
				return Integer.parseInt(sc.nextLine());
			}catch(NumberFormatException e) {
				System.out.println("Dato incorrecto, escriba un entero");
			}
		}
	}
	
	
}
	


