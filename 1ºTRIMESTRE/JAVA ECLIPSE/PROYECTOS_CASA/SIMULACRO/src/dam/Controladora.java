package dam;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Controladora {

public static ArrayList<Producto> lista = new ArrayList<>();
	
	public static void cargar(String fichero) {
		String linea;
		try (BufferedReader br=new BufferedReader (new FileReader (fichero))){
			
			while((linea=br.readLine())!=null) {
				if(linea.isEmpty()) {
					continue;
				}
				
				try {
					String[] datos= linea.split(";");
					
					int id=Integer.parseInt(datos[0]);
					String nombre= datos[1];
					int stock=Integer.parseInt(datos[2]);
					float precio=Float.parseFloat(datos[3]);
					LocalDate fechaAlta=LocalDate.parse(datos[4]);
					
					lista.add(new Producto(id,nombre,stock,precio,fechaAlta));
				}catch(NumberFormatException e) {
					System.out.println("Linea mal");
				}
			}
			
			System.out.println("Hay: " + lista.size() + " productos");
			
	
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println(e.getMessage());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
public static void insertar(String fichero, int id, String nombre, int stock, float precio) {
		
		LocalDate hoy=LocalDate.now();
		
		try(BufferedWriter bw=new BufferedWriter (new FileWriter (fichero, true))){
			bw.write(id + ";" + nombre + ";" + stock + ";" + precio + ";" + hoy);
			bw.newLine();
			
			lista.add(new Producto(id,nombre,stock,precio,hoy));
			 
		} catch (IOException e) {
			System.out.println("Error al escribir el fichero: " + e.getMessage());
		}
		
		System.out.println("Producto añadido correctamente");
	}
	
	public static Producto mostrarPorId (int id2) {
		for (Producto p : lista) {
			if(p.getId()==id2) {
				return p;
			}
		}
		return null;
	}
	
	public static void mostrar() {
		if(lista.isEmpty()) {
			System.out.println("Lista vacía");
			return;
		}
		for (Producto p : lista) {
			System.out.println(p);
		}
	
	}
	
}
