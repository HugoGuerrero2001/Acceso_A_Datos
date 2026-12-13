package ejemplo_File;
import java.io.*; //.io.File
import java.io.IOException;

public class Filess {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	String ruta= "D:" + File.separator + "Proyectos_Java_Hugo";
	
	//File f= new File(ruta);
	
	String fichero="fichero.txt";
	
	File f2=new File(ruta,fichero);  //crear fichero en la misma ruta
	
	try {
		f2.createNewFile();
	} catch (IOException e) {
		System.out.println("Error creando fichero: " + e.getMessage());
	}
	
	File f= new File(ruta);
	
	if(!f.exists()) {
		System.out.println("Ruta no encontrada");
		return;
	}
	
	
	File[] files=f.listFiles();
	
	
	if(files.length==0) { //null
		System.out.println("Directorio vacío");
		return;
	}
	
    for (File file : files) {
    	
    	if(file.isDirectory())  //sin llave  {}
    		System.out.println("[FILE]: " + file.getName());
    	else 
    		System.out.println("[DIR]:" + file.getName());
    	}
		
	}
	
	
	}


