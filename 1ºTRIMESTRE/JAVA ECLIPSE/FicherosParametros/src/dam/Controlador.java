package dam;

import java.io.File;

// Declaración constantes
public class Controlador {
	
	private static final String tab = "\t";

	//static 
	public static void listarArchivosyCarpetas(String ruta, int nivel) {
		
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
	    	//pinto un tabulador por cada nivel
	    	for(int i=0; i<nivel;i++) {
	    		System.out.print(tab);
	    	}
	    	
	    	System.out.print(tab);
	    	
	    	if(file.isDirectory()) { 	// si solo hay una linea de codigo sin llave  {}
	    		System.out.println("[DIR]: " + file.getName());
	    		
	    		//para hacerlo recursivo
	    		listarArchivosyCarpetas(file.getAbsolutePath(), nivel+1);
	    }
	    	else 
	    		System.out.println("[FILE]:" + file.getName());
	    	}
			
		}
	}

