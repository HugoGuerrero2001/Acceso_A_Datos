package dam;

import java.io.File;
import java.util.Scanner;

public class Recursiva_Ficheros {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);

		System.out.println("Introduzca la ruta");
		String ruta = leerString(sc);

		File carpeta = new File(ruta);

		if (!carpeta.exists() || !carpeta.isDirectory()) {
			System.out.println("No existe o no es carpeta");
			return;
		}

		System.out.println("Introduzca extensión: ");
		String ext = sc.nextLine();

		buscarExtension(carpeta, ext);

		listar(carpeta, 0);

		System.out.println("Saliendo del programa...");

	}

	public static void listar(File carpeta, int nivel) {
		File[] fs = carpeta.listFiles();

		if (fs == null) {
			return;
		}

		for (File f : fs) {
			for (int i = 0; i < nivel; i++) {
				System.out.println("\t");

				if (f.isDirectory()) {
					System.out.println("DIR: " + f.getName());
					listar(f, nivel + 1);
				} else {
					System.out.println("FILE: " + f.getName() + "-" + f.length() + " bytes");
				}
			}

		}
	}

	public static void buscarExtension(File carpeta, String ext) {
		File[] fs = carpeta.listFiles();
		if (fs == null) {
			return;
		}
		for (File f : fs) {
			if (f.isDirectory()) {
				buscarExtension(f, ext);
			} else if (f.getName().toLowerCase().endsWith(ext.toLowerCase())) {
				System.out.println(f.getAbsolutePath());
			}

		}
	}

	public static String leerString(Scanner sc) {
		while (true) {
			String texto = sc.nextLine().trim();
			if (!texto.isEmpty()) {
				return texto;
			}
			System.out.println("Vacío, vuelva a escribirlo");
		}

	}

	public static int leerEntero(Scanner sc) {
		while (true) {
			try {
				return Integer.parseInt(sc.nextLine());
			} catch (NumberFormatException e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

}
