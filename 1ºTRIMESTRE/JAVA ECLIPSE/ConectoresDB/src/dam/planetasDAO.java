package dam;

import java.util.*;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.*;

public class planetasDAO {

	private Connection con = null;

	public void setCon(Connection con) {
		this.con = con;
	}

	public void conectarBD() {

		// LEER DATOS DE CONFIGURACION
		Properties p = new Properties();

		try (FileInputStream fs = new FileInputStream("datos.conf");) {

			// Necesito cargar un fichero de tipo inputStream
			p.load(fs);
			
			//Para ver un error de donde viene
			//System.out.println("Leyendo: " + new java.io.File("datos.conf").getAbsolutePath());
			
			p.list(System.out);

		} catch (FileNotFoundException e) {
			e.getMessage();
		} catch (IOException e) {
			e.printStackTrace();
		}

		// Leemos los datos de conexión del fichero de configuracion
		// Si intento leer una propiedad que no existe en el fichero devuelve null
		// Si leo una propiedad que estña vacia, lo consulto con la funcion isEmpty()

		String gestorBD = p.getProperty("db.activo");
		System.out.println("Gestor BD: " + gestorBD);

		String driver = p.getProperty("driver");
		String url = p.getProperty("url");
		String nombreBD = p.getProperty("database");
		String user = p.getProperty("user");
		String password = p.getProperty("password");

		String puerto = p.getProperty("port");
		String ip = p.getProperty("ip");

		if (gestorBD.equals("sqlite")) {
			if (driver.isEmpty() || url.isEmpty() || nombreBD.isEmpty()) {
				System.out.println("Error de datos de conexión");
				return;
			}
			
		}else if (gestorBD.equals("postgresql")) {
				if (driver.isEmpty() || url.isEmpty() || nombreBD.isEmpty() || ip.isEmpty() || puerto.isEmpty()) {
					System.out.println("Error de datos de conexión");
					return;
			}
		}

		// Comprueba que la libreria esta cargada
		try {

			if (driver.isEmpty()) {
				System.out.println("Error fichero de configuración Driver vacío: ");
				return;
			}

			Class.forName(driver);

		} catch (ClassNotFoundException e) {
			System.out.println("Libreria JDBC no encontrada" + e.getMessage());
		}

		// Crea la conexion
		try {

			String sConexion = "";

			if (gestorBD.toLowerCase().equals("sqlite")) {
				sConexion = url + nombreBD;

				System.out.println("Datos de conexion: " + sConexion);

				con = DriverManager.getConnection(sConexion);

			} else if (gestorBD.toLowerCase().equals("postgresql")) {
				sConexion = url + ip + ":" + puerto + "/" + nombreBD;

				// url de conexion
				con = DriverManager.getConnection(sConexion, user, password);

			} else {
				System.out.println("Error configuración, no he podido conectar BBDD");
				return;

			}

			crearTabla(gestorBD);
			System.out.println("Conectado correctamente a BBDD Sqlite");

		} catch (SQLException e) {
			System.out.println("Error al conectar en BD: " + e.getMessage());
		}
	}

	public void cerrarConexion() {

		try {
			System.out.println("Cerrando conexion de BD...");

			if (con != null) {
				con.close();
			}
		} catch (SQLException e) {
			System.out.println("Error al cerrar la conexion: " + e.getMessage());
		}
	}

	public void crearTabla(String gestor) {
		String sql_table = "";
	
		//SQLITE
		if(gestor.equals("sqlite")){
			sql_table="CREATE TABLE IF NOT EXISTS planetas (" + 
					"id INTEGER PRIMARY KEY," + 
					"name TEXT NOT NULL," + 
					"type TEXT NOT NULL," + 
					"size REAL NOT NULL," + 
					"has_rings INTEGER NOT NULL DEFAULT 0," +  //booleano: 1 si 0 no
					"discovered_date TEXT NOT NULL" + 		  //fecha: formato YYYY-MM-DD
					");";
		}else if(gestor.equals("postgresql")) {
			sql_table="CREATE TABLE IF NOT EXISTS planetas (" + 
					"id SERIAL PRIMARY KEY," + 
					"name TEXT NOT NULL," + 
					"type TEXT NOT NULL," + 
					"size REAL NOT NULL," + 
					"has_rings INTEGER NOT NULL DEFAULT 0," + 
					"discovered_date TEXT NOT NULL" + 
					");";
				
		}
		

		try {

			Statement st = con.createStatement();
			st.executeUpdate(sql_table);

			System.out.println("Tabla creada correctamente");

		} catch (SQLException e) {
			System.out.println("Error al crear la tabla" + e.getMessage());
		}
	}

	public void insertarDatos(int id, String name, String type, int size, boolean rings, String fecha) {
		String sql = "INSERT INTO planetas values (?,?,?,?,?,?)";

		try (PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(2, name);
			ps.setString(3, type);
			ps.setInt(4, size);
			ps.setBoolean(5, rings);
			ps.setString(6, fecha);

			int filas = ps.executeUpdate();

			if (filas > 0) {
				System.out.println("Filas insertae2das: " + filas);
			} else {
				System.out.println("No se inserto ninguna fila");
			}

		} catch (SQLException e) {
			System.out.println("Error al insertar: " + e.getMessage());
		}
	}

	public void consultarPlaneta(String nombre) {
		String sql = "SELECT id, name, type, size, has_rings, discovered_date FROM planetas " + "WHERE name = ?;";

		try (PreparedStatement st = con.prepareStatement(sql)) {

			st.setString(1, nombre.toLowerCase());
			ResultSet out = st.executeQuery();

			while (out.next()) {
				System.out.println("id: " + out.getInt(1));
				System.out.println("nombre: " + out.getString(2));
				System.out.println("tipo: " + out.getString(3));
				System.out.println("tamaño: " + out.getFloat(4));
				System.out.println("Tiene anillos: " + out.getInt(5));
				System.out.println("Fecha: " + out.getString(6));
			}
			;

			// Cierra la conexión
			st.close();

		} catch (SQLException e) {
			System.out.println("Error al insertar: " + e.getMessage());
		}
	}

	public void updateAnillos(String nombre, int anillos) {
		String sql = "UPDATE planetas SET has_rings = ? WHERE name=? ;";

		try (PreparedStatement st = con.prepareStatement(sql)) {

			st.setInt(1, anillos);
			st.setString(2, nombre);

			int out = st.executeUpdate();

			if (out > 0) {
				System.out.println("Número de filas insertadas; " + out);
			}

			st.close();

		} catch (SQLException e) {
			System.out.println("Error al insertar planeta en DB" + e.getMessage());
		}

	}

	public void borrarPlaneta(int id) {
		String sql = "DELETE FROM planetas WHERE id=? ";

		try (PreparedStatement st = con.prepareStatement(sql)) {

			st.setInt(1, id);
			int out = st.executeUpdate();

			if (out == 0) {
				System.out.println("ID no encontrado " + id);
			} else {
				System.out.println("Número de filas borradas: " + out);
			}

			st.close();

		} catch (SQLException e) {
			System.out.println("Error al insertar planeta en DB" + e.getMessage());
		}
	}

}
