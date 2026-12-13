package dam;

import java.io.*;
import java.time.LocalDate;
import java.util.*;
public class Controladora {
	
	public static ArrayList<Modelo> lista = new ArrayList<>();

	public static void cargar(String fichero) {
		String linea;
		
		try(BufferedReader br=new BufferedReader (new FileReader (fichero))){
		
			while((linea=br.readLine())!=null) {
				if(linea.isEmpty()) {
					continue;
				}
					try {
						String[] datos = linea.split(";");
						String dni=datos[0];
						String nombre=datos[1];
						Float nota=Float.parseFloat(datos[2]);
						LocalDate fechaMatricula=LocalDate.parse(datos[3]);
						
						lista.add(new Modelo (dni,nombre,nota,fechaMatricula));
						
						
					}catch(NumberFormatException e) {
						System.out.println("Error de formato: " + e.getMessage());
					}
			}
			System.out.println("Se han cargado: " + lista.size() + " alumnos");
			
		}catch(FileNotFoundException e) {
			System.out.println("No encontrado");
		}catch(IOException e) {
			System.out.println("Error: " + e.getMessage());
		}
	}
	

	public static Modelo buscarPorDni(String dni2) {
		for (Modelo m : lista) {
			if(m.getDni().equalsIgnoreCase(dni2)) {
				return m;
			}
		}
		return null;
	}
	
	public static Modelo buscarDni(String dni1) {
		for (Modelo m : lista) {
			if(m.getDni().equalsIgnoreCase(dni1)) {
				return m;
			}
		}
		return null;
	}
	
	public static void alta(String fichero, String dni1, String nombre, Float nota, LocalDate hoy) {
		try(BufferedWriter bw=new BufferedWriter (new FileWriter (fichero,true))){
			bw.write(dni1 + ";" + nombre + ";" + nota + ";" + hoy);
			bw.newLine();
			lista.add(new Modelo(dni1,nombre,nota,hoy));
			
			System.out.println("Alumno añadido correctamente");
		}catch(IOException e) {
			System.out.println("Error: " + e.getMessage());
		}
		
	}
	
	public static void mostrar() {
		
		if(lista.isEmpty()) {
			System.out.println("Lista vacía");
			return;
		}
		for (Modelo modelo : lista) {
			System.out.println(modelo);
		}
	}
	
	public static void modificar (String fichero, Float nota2, String dni3) {
		for (Modelo m : lista) {
			if(m.getDni().equalsIgnoreCase(dni3)) {
			m.setNota(nota2);
			}
		}
		guardarTodo(fichero);
		System.out.println("Nota cambiada");
	}
	
	public static void guardarTodo(String fichero) {
		try(BufferedWriter bw=new BufferedWriter(new FileWriter(fichero))){
			for (Modelo m : lista) {
				bw.write(m.getDni() + ";" + m.getNombre() + ";" + m.getNota() + ";" + m.getFechaMatricula());
				bw.newLine();
				
			}
		}catch(IOException e) {
			System.out.println("Error al escribir: " + e.getMessage());
		}
	}
	
	public static void borrar(String fichero, String dniElim) {
		for (Modelo m : lista) {
			if(m.getDni().equalsIgnoreCase(dniElim)) {
				lista.remove(m);
				break;
			}
		}
		guardarTodo(fichero);
		System.out.println("Alumno borrado");
	}
	
	public static void aprobados() {
		int contador=0;
		for (Modelo m : lista) {
			if(m.getNota()>=5.0) {
				System.out.println(m);
				contador++;
			}	
		}
		System.out.println("Total aprobados: " + contador);
	}
}

