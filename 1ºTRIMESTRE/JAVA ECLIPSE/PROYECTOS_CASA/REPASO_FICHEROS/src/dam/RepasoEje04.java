package dam;

import java.time.*;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.io.*;
public class RepasoEje04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner (System.in);
		
		if(args.length==0) {
			System.out.println("Pase el nombre del fichero por argumentos");
			return;
		}
		
		String fichero=args[0];
		
		cargar(fichero);
		
		int op;
		
		do {
			
			System.out.println();
			System.out.println("************************");
			System.out.println("         MENÚ           ");
			System.out.println("************************");
			System.out.println("1. Mostrar personas");
			System.out.println("2. Dar de alta");
			System.out.println("3. Buscar por DNI");
			System.out.println("4. Salir");
			System.out.println();
			System.out.println("Elija una opción: ");
			
			op=leerEntero(sc);
			
			
			switch(op) {
			
			case 1:
				mostrar();
				break;
				
			case 2:
				alta(fichero, sc);
				break;
				
			case 3: 
				System.out.println("Introduzca dni a buscar");
				String dni2=sc.nextLine();
				
				Modelo encontrado=buscarDni(dni2);
				
				if(encontrado !=null) {
					System.out.println(encontrado);
				}else {
					System.out.println("No hay ninguna persona con ese DNI");
				}
				break;
				
			case 4:
				System.out.println("Saliendo del programa...");
				break;
				
				default:
					System.out.println("Opción incorrecta");
					break;
			}
		}while(op!=4);

	}
	
	public static ArrayList<Modelo> lista = new ArrayList<>();
	
	public static void cargar(String fichero) {
		
		try(BufferedReader br=new BufferedReader(new FileReader (fichero))){
			
			String linea;
			while((linea=br.readLine())!=null) {
				if(linea.isEmpty()){
					continue;
				}
				
				String[] d= linea.split(";");
				
				try {
					int id= Integer.parseInt(d[0]);
					String nombre = d[1];
					String dni= d[2];
					LocalDate fechaAlta = LocalDate.parse(d[3]);
					
					lista.add(new Modelo(id, nombre, dni, fechaAlta));
					
				}catch(NumberFormatException  | DateTimeParseException e)  {
					System.out.println(e.getMessage());
					System.out.println("Linea incorrecta: " + linea);
				}
			}
			
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("Hay: " + lista.size() + " personas");
	}
	
	public static void mostrar() {
		for (Modelo m : lista) {
			System.out.println(m);
		}
	}
	
	public static void alta(String fichero, Scanner sc) {
	
		System.out.println("Introduzca un id: ");
		int id=leerEntero(sc);
	
		System.out.println("Introduzca un nombre");
		String name=sc.nextLine();
		
		System.out.println("Introduzca un DNI");
		String dni=sc.nextLine();
		
		
		LocalDate hoy=LocalDate.now();
		
		if(!dni.matches("[0-9]{8}[A-Z]")) {
			System.out.println("Formato de DNI incorrecto");
			return;
		}
		
		if(buscarDni(dni)!=null) {
			System.out.println("Ya existe una persona con ese DNI");
			return;
		}
		
		try(BufferedWriter bw = new BufferedWriter (new FileWriter (fichero, true))){
			
			bw.write(id + ";" + name + ";" + dni +";" + hoy);
			bw.newLine();
			
			lista.add(new Modelo (id,name,dni,hoy));
			System.out.println("Persona añadida correctamente");
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("Error al escribir: " + e.getMessage());
			
			}
	}
	
	public static Modelo buscarDni(String dni2) {
		
		for (Modelo m : lista) {
			if(m.getDni().equalsIgnoreCase(dni2)) {
				return m;
			}
		}
		return null;
	}
	
	public static int leerEntero(Scanner sc) {

		while(true) {
			try {
				return Integer.parseInt(sc.nextLine());
			}catch(NumberFormatException e) {
				System.out.println("Dato incorrecto, escriba un número: ");
			}
		}
	}

}
