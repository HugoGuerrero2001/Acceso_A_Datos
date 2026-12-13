package dam;

import java.io.*;
import java.util.*;
public class Eje03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner (System.in);
		
		if(args.length==0) {
			System.out.println("Escriba el nombre del fichero en argumentos");
			return;
		}
		String fichero=args[0];
		
		String texto;
		
		
		try(BufferedWriter bw = new BufferedWriter(new FileWriter(fichero, true))){
		
			do {
				
				System.out.println("Escriba una frase (fin para terminar)");
				texto=sc.nextLine();
				
				if(!texto.equals("fin")) {
					bw.write(texto);
					bw.newLine();
				}
			
			
			}while(!texto.equals("fin"));
			
			System.out.println("TEXTO GUARDADO EN FICHERO: " + fichero);
			
		
		}catch(IOException e) {
			System.out.println("Error al escribir el fichero: " + e.getMessage());
		}
		
		
	}



}
