package dam;

import java.util.*;
import java.sql.*;
import java.io.*;


public class PedidosDAO {

	private Connection con = null;
	
	private String gestor;
	
	public void conectarBD() {
		
		// 1. Leer el fichero de configuración
		Properties p = new Properties();

		try (FileInputStream fs = new FileInputStream("datos.ini")) {
			p.load(fs);
		} catch (IOException e) {
			System.out.println("No se pudo leer datos.ini: " + e.getMessage());
			return;
		}
		
		//Conectar bbdd
		gestor = p.getProperty("db.activo");
		System.out.println("Gestor DB: " + gestor);
		
		//Leer datos del gestor SQLite
		String driver = p.getProperty("sqlite.driver");
		String url = p.getProperty("sqlite.url");
		String nombreBD = p.getProperty("sqlite.database");
		String user = p.getProperty("sqlite.user");
		String pass = p.getProperty("sqlite.password");
		
		try {
			Class.forName(driver)
		}
	}
	

	
}
