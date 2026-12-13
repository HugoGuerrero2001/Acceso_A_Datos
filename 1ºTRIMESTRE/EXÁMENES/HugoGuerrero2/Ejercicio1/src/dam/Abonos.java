package dam;
import java.io.*;
import java.util.*;
public class Abonos {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AbonosDAO a = new AbonosDAO();
		
		a.conectar();
		if(!a.estaConectado()) {
			System.out.println("No hay conexión");
			return;
		}
		a.crearTabla();
		
		Scanner sc = new Scanner (System.in);
		int op;
		
		do {
			
			System.out.println();
			System.out.println("===========MENÚ==========");
			System.out.println("1. Insertar abono");
			System.out.println("2. Buscar abono por código");
			System.out.println("3. Consultar abonos activos");
			System.out.println("4. Actualizar precio del abono");
			System.out.println("5. Borrar abono por código");
			System.out.println("6. Mostar todos los abonos");
			System.out.println("7. Salir del programa");
			System.out.println();
			
			System.out.println("Introduzca la opción deseada: ");
			op=leerEntero(sc);
			
			switch(op) {
			case 1:
				System.out.println("Introduzca código de abono");
				String codigo=leerString(sc);
				
				if(a.existeAbono1(codigo)) {
					System.out.println("Ya existe un abono con ese código");
					break;
				}
				
				System.out.println("Introduzca su correo");
				String correo = leerString(sc);
				System.out.println("Introduzca el precio");
				double precio = leerDecimal(sc);
				
				a.insertarAbono(codigo, correo, precio);
				
				break;
				
			case 2:
				System.out.println("Introduzca el código de su abono");
				String cod2=leerString(sc);
				
				a.buscarAbono(cod2);
				break;
				
			case 3:
				break;
				
			case 4:
				System.out.println("Introduzca el id de su abono");
				int id1=leerEntero(sc);
				
				
				System.out.println("Introduzca el precio a modificar");
				double precio1=leerDecimal(sc);
				
				a.actualizarPrecio(id1, precio1);
				System.out.println("Cambios actualizados: ");
				a.listar();
				break;
				
			case 5: 
				System.out.println("Introduzca su código de abono");
				String codB=leerString(sc);
				
				if(!a.existeAbono1(codB)) {
					System.out.println("No hay ningun abono con ese código");
					break;
				}
				
				a.borrarAbono(codB);
				break;
				
			case 6:
				System.out.println("Listando....");
				a.listar();
				break;
				
			case 7:
				System.out.println("Saliendo del programa...");
				break;
				
			default:
				System.out.println("Opción no válida, vuelva a intentarlo");
				break;
				
				
				
			}
			
		}while(op!=7);
		
		sc.close();
		a.cerrarConexion();
		
	}
	
	public static int leerEntero(Scanner sc) {
		while(true) {
			try {
				return Integer.parseInt(sc.nextLine());
			}catch(NumberFormatException e) {
				System.out.println("Formato incorrecto: " + e.getMessage());
			}
		}
	}
	
	public static double leerDecimal(Scanner sc) {
		while(true) {
			try {
				return Double.parseDouble(sc.nextLine());
			}catch(NumberFormatException e) {
				System.out.println("Formato incorrecto: " + e.getMessage());
			}
		}
	}
	public static String leerString (Scanner sc) {
		while(true) {
			String texto = sc.nextLine().trim();
			if(!texto.isEmpty()) {
				return texto;
			}
			System.out.println("Vacío, vuelva a escribir");
		}
	}

}
