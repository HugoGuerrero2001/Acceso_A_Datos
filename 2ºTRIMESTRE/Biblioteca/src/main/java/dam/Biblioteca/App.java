package dam.Biblioteca;
import jakarta.persistence.*;
import java.util.*;
import java.time.*;

public class App {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        Controlador c = new Controlador();
        
        int op;
     
        do {
        	System.out.println();
        	System.out.println("==============MENÚ===============");
        	System.out.println("1. Dar de alta un socio");
        	System.out.println("2. Registrar un préstamo a un socio por su carnet");
        	System.out.println("3. Buscar un socio por carnet y mostrar sus préstamos");
        	System.out.println("4. Mostrar todos los socios");
        	System.out.println("5. Borrar socio por su carnet");
        	System.out.println("6. Borrar socio por su id");
        	System.out.println("7. Borrar un préstamo por su posición en el listado");
        	System.out.println("8. Modificar el teléfono de un socio a partir de su carnet");
        	System.out.println("9. Ampliar los días de un préstamo");
        	System.out.println("0. Salir");
        	System.out.println();
        	System.out.println("Introduzca una opción: ");
        	op=leerEntero(sc);
        	
        	switch(op) {
        	case 1:{
        		System.out.println("Introduzca el carnet de socio");
        		String carnet = leerCarnet(sc);
        		System.out.println("Introduzca su nombre");
        		String nombre = leerString(sc);
        		System.out.println("Introduzca su teléfono");
        		String telefono = leerTelefono(sc);
        		
        		c.insertarSocio(carnet, nombre, telefono);
        		break;
        	}
        	case 2: {
        		System.out.println("Introduzca el carnet de socio a buscar");
        		String carnet = leerCarnet(sc);
        		System.out.println("Introduzca el título del libro");
        		String titulo = leerString(sc);
        		System.out.println("Introduzca la fecha del préstamo");
        		LocalDate fecha = leerFecha(sc);
        		System.out.println("Introduzca los días del préstamo");
        		int dias = leerEnteroPositivo(sc);
        		
        		c.añadirPrestamo(carnet, titulo, fecha, dias);
        		break;
        	}
        	case 3: {
        		System.out.println("Introduzca el carnet de socio a buscar");
        		String carnet = leerCarnet(sc);
        		
        		c.mostrarSocioYPrestamos(carnet);
        		break;
        	}
        	
        	case 4: {
        		System.out.println("Listando...");
        		c.listarSocios();
        		break;
        	}
        	case 5: {
        		System.out.println("Introduzca el carnet de socio a borrar");
        		String carnet = leerCarnet(sc);
        		c.borrarSocio(carnet);
        		break;
        	}
        	case 6: {
        		System.out.println("Listando socios....");
        		c.listarSocios();
        		System.out.println("Introduzca el id de socio a borrar");
        		Long id = leerLong(sc);
        		c.borrarSocioId(id);
        		break;
        	}
        	case 7: {
        		System.out.println("Introduzca el carnet de socio");
        		String carnet = leerCarnet(sc);
        		c.mostrarSocioYPrestamos(carnet);
        		System.out.println("Introduzca posición del préstamo que quiere borrar");
        		int pos = leerEntero(sc);
        		
        		c.borrarPrestamo(carnet, pos);
        		break;
        	}
        	case 8: {
        		System.out.println("Introduzca el carnet del socio a modificar");
        		String carnet = leerCarnet(sc);
        		System.out.println("Introduzca el nuevo teléfono que quiere modificar");
        		String nuevoTelefono = leerTelefono(sc);
        		
        		c.modificarSocio(carnet, nuevoTelefono);
        		break;
        	}
        	
        	case 9: {
        		System.out.println("Introduzca el carnet del socio");
        		String carnet = leerCarnet(sc);
        		c.mostrarSocioYPrestamos(carnet);
        		System.out.println("Introduzca la posición del préstamo a buscar");
        		int pos = leerEntero(sc);
        		System.out.println("Introduzca los días que quiere añadir");
        		int diasExtra = leerEnteroPositivo(sc);
        		
        		c.ampliarDias(carnet, pos, diasExtra);
        		break;
        	}
        	case 0:{
        		System.out.println("Saliendo del programa...");
        		c.cerrar();
        		break;
        	}
        	default:
        		System.out.println("Opción NO válida, intente de nuevo: ");
        		break;
        	}
        }while(op!=0);
    }
    
    public static int leerEntero(Scanner sc) {
    	while(true) {
    		try {
    			return Integer.parseInt(sc.nextLine().trim());
    		}catch(NumberFormatException e) {
    			System.out.println("Formato incorrecto: " + e.getMessage());
    		}
    	}
    }
    
    public static int leerEnteroPositivo(Scanner sc) {
    	while(true) {
    		try {
    			int n =Integer.parseInt(sc.nextLine().trim());
    			if(n>0) {
    				return n;
    			}
    			System.out.println("Ha de ser mayor que 0: intente otra vez: ");
    			
    		}catch(NumberFormatException e) {
    			System.out.println("Formato incorrecto: " + e.getMessage());
    		}
    	}
    }
    
    public static String leerCarnet(Scanner sc) {
    	while(true) {
    		String carnet = sc.nextLine().trim().toUpperCase();
    		if(carnet.matches("[A-Z]{2}\\d{4}")) {
    			return carnet;
    		}
    		System.out.println("Formato incorrecto leerCarnet");
    	}
    }
    
    public static String leerString(Scanner sc) {
    	while(true) {
    		String texto = sc.nextLine().trim();
    		if(!texto.isBlank()) {
    			return texto;
    		}
    		System.out.println("No puede estar vacío, intente de nuevo: ");
    	}
    }
    
    public static Long leerLong(Scanner sc) {
    	while(true) {
    		try{
    			return Long.parseLong(sc.nextLine().trim());
    		}catch(NumberFormatException e) {
        		System.out.println("Formato incorrecto: leerLong " + e.getMessage());
    	}
    	}
    }
    
    public static String leerTelefono(Scanner sc) {
    	while(true) {
    		String telefono = sc.nextLine().trim();
    		if(telefono.matches("\\d{9}")) {
    			return telefono;
    		}
    		System.out.println("Formato incorrecto leerTelefono");
    	}
    }
    
    public static LocalDate leerFecha (Scanner sc) {
    	while (true) {
    		try {
    			return LocalDate.parse(sc.nextLine().trim());
    		}catch(DateTimeException e) {
    			System.out.println("Formato incorrecto: " + e.getMessage());
    		}
    	}
    }
    
}
