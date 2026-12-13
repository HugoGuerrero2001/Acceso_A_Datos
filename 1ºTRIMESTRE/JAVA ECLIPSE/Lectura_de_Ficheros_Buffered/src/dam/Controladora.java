package dam;

import java.io.*;
import java.util.ArrayList;


public class Controladora {
	
	private static final int FIN_LINEA= 10;
	private static final int FIN_FICHERO= -1;
	
	public void leerFichero(String nomFic) {

	try (FileReader fr= new FileReader(nomFic)) {
		
		int leido=fr.read();
		
		String cadena= "";
		
		ArrayList<String> lineas= new ArrayList<String>();
		
		while (leido!=-FIN_FICHERO) {
			
			if(leido !=FIN_LINEA) { // Caracter ASCII de final de linea
				cadena += (char)leido;
			}else {
				lineas.add(cadena);
				cadena="";
			}
			
			leido=fr.read();
		}
		 //He terminado de leer
		fr.close();
		
		for (String linea : lineas) {
			
			System.out.println(linea);
			
		}
		
	}catch(FileNotFoundException e){
		System.out.println("Error al leer el fichero: " + e.getMessage());
		
	} catch (IOException e) {
		System.out.println("Error Leer Fichero: " + e.getMessage());
		// TODO: handle exception
	}catch(Exception e) {
		System.out.println("Error al leer fichero: " + e.getMessage());
	}
  }
	

	
	public void EscribirFichero (String nFic, String texto) {
		
		try (BufferedWriter bw=new BufferedWriter(new FileWriter (nFic, true))) {
			//FileWriter fw=new FileWriter (nFic,true
			bw.write(texto);
			
			bw.newLine(); //fw.append(S)
			
			bw.close();
			
			
		} catch (IOException e) {
			// TODO: handle exception
			System.out.println("Error IO leer fichero: " + e.getMessage());
		}catch(Exception e) {
			System.out.println("Error leer fichero: " + e.getMessage());
		}
	}
}

