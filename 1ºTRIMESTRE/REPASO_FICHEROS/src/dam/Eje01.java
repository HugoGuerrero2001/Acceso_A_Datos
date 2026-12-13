package dam;

import java.io.*;

public class Eje01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	String ruta = "C:" + File.separator + "hugo";
	
	File carpeta = new File (ruta);
	
	
	
	if(!carpeta.exists()) {
		carpeta.mkdir();
		System.out.println("Carpeta creada");	
	}
	

	File nuevo = new File (carpeta, "hola.txt");
	File carp2 = new File (carpeta, "docs");
	carp2.mkdir();
	
	try {
		if(nuevo.createNewFile()) {
			System.out.println("Fichero creado");
		}else {
			System.out.println("EL fichero ya existía");
		}
		
		
	}catch(IOException e) {
		System.out.println("Error al crear el fichero" + e.getMessage());
	}
	
	
	File[] contenido = carpeta.listFiles();
	
	if(contenido == null || contenido.length==0) {
		System.out.println("Carpeta vacía");
		return;
	}
	
	
	for (File f: contenido) {
		if(f.isDirectory()) {
			System.out.println("[DIR] " + f.getName());
		}else {
			System.out.println("[FILE] " + f.getName());
		}
	}
	
	
	
	
	}

}
