package dam;

import java.io.*;

public class Eje02 {

	public static void main(String[] args){
		// TODO Auto-generated method stub
		
		
		if(args.length==0) {
			System.out.println("Pasa el nombre del fichero por argumentos");
			return;
		}
		
		String fichero = args[0];

		//nombre del fichero que queremos leer
		String fichero2 = "datos.txt";
		int contador=0;
		
		//FileREader abre el fichero
		try(BufferedReader br = new BufferedReader (new FileReader(fichero))){
			String linea;
			int num=1;
			
			//Leemos hasta que linea sea null
			while((linea=br.readLine()) !=null) {
				System.out.println(num + ": " + linea);
				num++;
				contador++;
			}
			
			
		}catch(FileNotFoundException e) {
			System.out.println("No existe el fichero: " + fichero);
		}catch(IOException e) {
			System.out.println("Error al leer: " + e.getMessage());
		}
		
		System.out.println("TOTAL: " + contador + " lineas");
		
	}

}
