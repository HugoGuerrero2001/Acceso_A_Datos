package dam;

import java.util.*;
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		DAO d = new DAO();
		
		d.conectarBD();
		if(!d.estaConectado()) {
			System.out.println("No hay conexión");
			return;
		}
		
		d.crearTabla();
		
		Scanner sc = new Scanner (System.in);
		int op;
		
		do {
		
			System.out.println();
			System.out.println("============MENÚ==============");
			System.out.println("1. Alta de pedido");
			System.out.println("2. Buscar pedido");
			System.out.println("3. Ver todos los pedidos");
			System.out.println("4. Modificar importe");
			System.out.println("5. Borrar pedido");
			System.out.println("0. Salir");
			System.out.println();
			System.out.println("Introduzca la opción deseada: ");
			
			op=leerEntero(sc);
			
			switch(op) {
			case 1:
				System.out.println("Introduzca el número de pedido");
				String num=leerString(sc);
				
				if(d.existePedido(num)) {
					System.out.println("Ese número de pedido ya existe, vuelva a intentarlo");
					break;
				}
				System.out.println("Introduzca su nombre");
				String nombre=leerString(sc);
				System.out.println("Introduzca el importe");
				float importe=leerDecimal(sc);
				
				d.insertar(num, nombre, importe);
				break;
				
			case 2:
				System.out.println("Introduzca número de pedido a buscar");
				String numBuscar=leerString(sc);
				
				d.buscarPedido(numBuscar);
				
				break;
				
			case 3:
				d.listar();
				break;
				
			case 4:
				System.out.println("Introduzca el número de pedido");
				String numMod=leerString(sc);
				System.out.println("Introduzca el importe a modificar");
				float importeMod=leerDecimal(sc);
				
				d.modificar(numMod, importeMod);
				break;
				
			case 5:
				System.out.println("Introduzca el número de pedido a borrar");
				String numBor=leerString(sc);
				
				d.borrar(numBor);
				break;
				
			case 0:
				System.out.println("Saliendo del programa...");
				break;
				
			default:
				System.out.println("Opción no válida, vuelva a intentarlo");
				break;
					
				
			}
		}while(op!=0);
		
		sc.close();
		d.cerrarConexion();
		
	}
	
	public static int leerEntero(Scanner sc) {
		while(true) {
			try {
				return Integer.parseInt(sc.nextLine());
			}catch(NumberFormatException e) {
				System.out.println("Dato incorrecto, escriba un entero");
			}
		}
	}
	
	public static Float leerDecimal(Scanner sc) {
		while(true) {
			try {
				return Float.parseFloat(sc.nextLine());
			}catch(NumberFormatException e) {
				System.out.println("Dato incorrecto, escriba un entero");
			}
		}
	}
	
	public static String leerString(Scanner sc) {
		while(true) {
			String texto=sc.nextLine().trim();
			if(!texto.isEmpty()) {
				return texto;
			}
			System.out.println("Texto vacío, vuelva a escribirlo");
		}
	}
	
	

}
