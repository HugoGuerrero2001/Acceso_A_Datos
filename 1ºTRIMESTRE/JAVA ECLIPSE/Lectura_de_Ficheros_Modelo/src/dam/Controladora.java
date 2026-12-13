package dam;

import java.io.*;
import java.util.*;
import java.util.ArrayList;

public class Controladora {
	
	private static final int FIN_LINEA= 10;
	private static final int FIN_FICHERO= -1;
	
	public void leerFichero(String nomFic, Modelo m) {

	try (BufferedReader br= new BufferedReader(new FileReader (nomFic))) {
		//try (FileReader fr= new FileReader(nomFic))
		
		String linea= "";
		
		while((linea= br.readLine()) !=null) {
			
			// Separa los datos en un array de String mediante separador
			String[] datos =linea.split(";");
			
			try {
				int id=Integer.parseInt(datos[0]);
				String nombre=datos[1];
				String dni=datos[2];
				
				// Inserto en el ArrayList
				m.insertaRegistro(id, nombre, dni);
				
				m.escribirModelo();
			
			}catch(InputMismatchException e) {
				System.out.println("Error al convertir datos " + e.getMessage());
			}
			
			
			
		}
	
		 //He terminado de leer
		br.close();
		
		
		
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
			
			bw.newLine(); //fw.append(S)
			
						//bw.flush();
			bw.close();
			
			
		} catch (IOException e) {
			// TODO: handle exception
			System.out.println("Error IO leer fichero: " + e.getMessage());
		}catch(Exception e) {
			System.out.println("Error leer fichero: " + e.getMessage());
		}
	}
}

