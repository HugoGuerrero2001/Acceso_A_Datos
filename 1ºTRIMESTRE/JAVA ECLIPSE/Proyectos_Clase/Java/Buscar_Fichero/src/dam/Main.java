package dam;

import dam.Encontrar_fichero;
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		if(args.length==0) {
			System.out.println("Debes pasar una ruta");
			return;
		}
		
		for (String s : args) {
			System.out.println(s);
		}
		
		Encontrar_fichero ef=new Encontrar_fichero();
		
		String n="Hola.txt";
		
		ef.encontrarFichero(args[0], n);
		
		


	}

}
