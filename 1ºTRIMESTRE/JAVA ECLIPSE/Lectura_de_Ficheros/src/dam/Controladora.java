package dam;

import java.io.*;
import java.util.ArrayList;

public class Controladora {
	
	private static final int FIN_LINEA= 10;
	private static final int FIN_FICHERO= -1;
	
	public void leerFichero(String nomFic) {

	try (BufferedReader br= new BufferedReader(new FileReader (nomFic))) {
		//try (FileReader fr= new FileReader(nomFic))
		
		ArrayList<String> lineas= new ArrayList<String>();
		
		String linea= "";
		
		while((linea= br.readLine()) !=null) {
			lineas.add(linea);
			
		}
	
		 //He terminado de leer
		br.close();
		
		for (String l: lineas) {
			
			System.out.println(l);
			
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
		
		try (BufferedWriter bw= new BufferedWriter(new FileWriter(nFic,true))) {
			//FileWriter fw=new FileWriter (nFic,true)
			bw.write(texto);
			
			bw.append('\n'); //fw.append(S)
			
			bw.flush();
			bw.close();
			
			
		} catch (IOException e) {
			// TODO: handle exception
			System.out.println("Error IO leer fichero: " + e.getMessage());
		}catch(Exception e) {
			System.out.println("Error leer fichero: " + e.getMessage());
		}
	}
}

