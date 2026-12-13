package dam;

import java.util.*;
import java.io.*;
import java.util.ArrayList;
public class MainFicheroModelo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		if(args.length==0) {
			System.out.println("Parámetros incorrectos: " + "Escribe el nombre del fichero a leer");
			return;
		}
		
		
		Vista v=new Vista();
		
		v.menuInteractivo(args[0]);
		
		
	}

}
