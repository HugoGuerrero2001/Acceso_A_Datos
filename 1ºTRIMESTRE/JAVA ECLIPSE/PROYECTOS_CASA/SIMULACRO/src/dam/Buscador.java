package dam;

import java.util.*;
import java.io.*;

public class Buscador {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		if(args.length==0) {
			System.out.println("Introduzca el fichero en los argumentos");
			return;
		}
		String ruta=args[0];
		
		File carpeta=new File(ruta);
		
		if(!carpeta.exists() | !carpeta.isDirectory()){
			System.out.println("No existe esa carpeta");
			return;
		}
		
		int opcion;
		do {
			System.out.println();
			System.out.println("MENÚ INTERACTIVO");
			System.out.println("****************");
			System.out.println("1. Buscar por extensión");
			System.out.println("2. Buscar por tamaño");
			System.out.println("3. Salir");
			System.out.println();
			System.out.println("Elija una opción: ");
			
			opcion=leerEntero(sc);
			
			switch(opcion) {
			case 1:
				System.out.println("Inserte extensión a buscar: ");
				String extension=sc.nextLine();
				 buscarExtension(carpeta, extension);
				 break;
				 
				 
			case 2:
				System.out.println("Inserte tamaño a buscar: ");
				int tamaño=leerEntero(sc);
				
				buscarTamaño(carpeta,tamaño);
				break;
				
			case 3: 
				System.out.println("Saliendo del programa...");
				break;
				
				default:
					System.out.println("Opción incorrecta");
					break;
			}
		}while(opcion!=3);
		
		
				
	}
	
	public static int leerEntero(Scanner sc) {
		while(true) {
			try {
				return Integer.parseInt(sc.nextLine());
			}catch(NumberFormatException e) {
				System.out.println("Dato incorrecto, ha de poner un número entero");
			}
		}
	}
	
	public static void buscarExtension(File carpeta, String extension) {
        File[] fs = carpeta.listFiles();
        if (fs == null) return;
        for (File f : fs) {
            if (f.isDirectory()) {
                buscarExtension(f, extension);
            } else if (f.getName().toLowerCase().endsWith(extension.toLowerCase())) {
                System.out.println(f.getAbsolutePath());
            }
        }
    }
	
	public static void buscarTamaño(File carpeta, Integer tamaño) {
		File[] fs = carpeta.listFiles();
		
		if(fs == null) return;
		
		for (File f : fs) {
			if(f.isDirectory()) {
				buscarTamaño(f,tamaño);
			}else if(f.length()>=tamaño) {
				System.out.println(f.getName() + "-" + f.length() + " bytes");
			}
		}
	}

}
