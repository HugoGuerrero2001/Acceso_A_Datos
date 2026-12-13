package dam;

import java.io.*;
public class Encontrar_fichero {

	
	public static void encontrarFichero(String ruta, String fichero) {
		
		// Crea objeto que apunta a esa ruta
		File f=new File(ruta);
		
		// Si la ruta no existe
		if(!f.exists()) {
			System.out.println("Ruta no encontrada");
			return;
		}
		 
		// Listar la ruta
		File[] files=f.listFiles();
		
		if(files.length==0) {
			System.out.println("Directorio vacío");
			return;
		}
		
		//for-each para la ruta listada
		for(File fl:files) {
			
			//comparar el nombre del archivo y buscando si es igual a archivo 
			if(fl.isFile()) {
				if(fl.getName().equals(fichero)) {
					
					System.out.println("Archivo encontrada: " + fl.getAbsolutePath()); //se pone fl por el for
					return;
				
				}
			}else if(fl.isDirectory()) {
				encontrarFichero(fl.getAbsolutePath(), fichero);
			}
		}
		
		//Si no se ha encontrado el archivo---
		System.out.println("Archivo no encontrado");
		
		
	}
	
	
}
