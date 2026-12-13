package dam;

import java.io.*;
import java.sql.*;
import java.util.*;

public class PlanetasDAO {

		private Connection con = null;
		private String gestorBD = "";
		
		//======CONECTAR BBDD======
		
		public void conectarBD() {
			
			Properties p = new Properties();
			try(FileInputStream fs = new FileInputStream("datos.ini")){
				p.load(fs);
			}catch(IOException e) {
				System.out.println("No se encuentra el fichero: " + e.getMessage());
				return;
			}
			
			gestorBD = p.getProperty("db.activo", "").toLowerCase().trim();
			
			String driver = p.getProperty(gestorBD + ".driver",""); //si hay .driver, da eso, si no, devuelve texto vacío
			String url = p.getProperty(gestorBD + ".url","");
			String nombreBD = p.getProperty(gestorBD + ".database","");
			String user = p.getProperty(gestorBD + ".user","");
			String password = p.getProperty(gestorBD + ".password","");
			String ip = p.getProperty(gestorBD + ".ip","");
			String puerto = p.getProperty(gestorBD + ".port","");
			
			if (driver.isEmpty()) {
				System.out.println("Error: driver vacío en el fichero de configuración");
				return;
			}
			
			try {
				Class.forName(driver);
			}catch(ClassNotFoundException e) {
				System.out.println("Librería no encontrada: " + e.getMessage());
				return;
			}
			
			try {
				String sConexion;
				if(gestorBD.equals("sqlite")) {
					sConexion = url + nombreBD;
					con=DriverManager.getConnection(sConexion);
					
				}else if (gestorBD.equals("postgresql")) {
					sConexion = url + ip + ":" + puerto + "/" + nombreBD;
					con = DriverManager.getConnection(sConexion,user,password);
					
				}else {
					System.out.println("Gestor no soportado: " + gestorBD);
					return;
				}
				
				System.out.println("Conectado correctamente a " + sConexion);
				
			}catch(SQLException e) {
				System.out.println("Error al conectar en BBDD: " + e.getMessage());
			}
		}
		
		public boolean estaConectado() {
			return con !=null;
		}
		
		public void cerrarConexion() {
			try {
				if (con !=null) {
					con.close();
					System.out.println("Conexión cerrada");
				}
			}catch(SQLException e) {
				System.out.println("Error al cerrar la conexión: " + e.getMessage());
			}
		}
		
		public void crearTabla() {
			String id;
			if(gestorBD.equals("postgresql")) {
				id = "id SERIAL PRIMARY KEY,";
			}else {
				id = "id INTEGER PRIMARY KEY AUTOINCREMENT,";
			}
			
			String sql = "CREATE TABLE IF NOT EXISTS planetas ("
					+ id
					+ "name TEXT NOT NULL,"
					+ "type TEXT NOT NULL,"
					+ "size REAL NOT NULL,"
					+ "has_rings INTEGER NOT NULL DEFAULT 0,"
					+ "discovered_date TEXT"
					+ ")";
			
			try(Statement st = con.createStatement()){
				st.executeUpdate(sql);
				System.out.println("Tabla creada / abierta correctamente");
			}catch(SQLException e) {
				System.out.println("Error al crear la tabla: " + e.getMessage());
			}
		}
		
		public void insertarPlaneta(String name,String type, double size, boolean rings, String fecha) {
			String sql = "INSERT INTO planetas (name, type, size, has_rings, discovered_date) "
					+ "VALUES (?, ?, ?, ?, ?)";
			
			try(PreparedStatement ps = con.prepareStatement(sql)){
				ps.setString(1, name);
				ps.setString(2, type);
				ps.setDouble(3, size);
				ps.setInt(4,rings ? 1 : 0);
				ps.setString(5, fecha);
				
				int filas = ps.executeUpdate();
				System.out.println("Filas insertadas: " + filas);
				
			}catch(SQLException e) {
				System.out.println("Error al insertar: " + e.getMessage());
			}
			
		}
		
		//======LISTAR PLANETAS====== (SELECT, solo tienen los resultsets)
		public void listarPlanetas() {
			//String sql = "SELECT id, name, type, size, has_rings, discovered_date FROM planetas";
			String sql = "SELECT * FROM planetas";
			
			try(PreparedStatement ps = con.prepareStatement(sql); //contiene la consulta para enviar (preparada)
				ResultSet rs = ps.executeQuery()){
					
				System.out.println("ID | NOMBRE | TIPO | TAMAÑO | ANILLOS | FECHA");
				while (rs.next()) { //mientras haya filas... True si hay, False si no
					int id = rs.getInt("id");
					String name = rs.getString("name");
					String type = rs.getString("type");
					double size = rs.getDouble("size");
					String anillos = rs.getInt("has_rings")==1 ? "Sí" : "No";
					String fecha = rs.getString("discovered_date");
					
					System.out.println(id + " | " + name + " | " + type + " | " + size + " | " + anillos + " | " + fecha);
				}
			}catch(SQLException e) {
				System.out.println("Error al listar: " + e.getMessage());
			}
				
		}
		
		public void modificarPlaneta (int id, String name, String type, double size) {
			
			String sql = "UPDATE planetas SET name = ?, type=?, size=? WHERE id = ?";
			
			try(PreparedStatement ps = con.prepareStatement(sql)){
				ps.setString(1, name);
				ps.setString(2, type);
				ps.setDouble(3, size);
				ps.setInt(4, id);
				
				int filas = ps.executeUpdate();
				
				if(filas==0) {
					System.out.println("No existe ningun planeta con ese id " + id);
				}else {
					System.out.println("Filas modificadas: " + filas);
				}
			}catch(SQLException e) {
				System.out.println("Error al modificar: " + e.getMessage());
			}
		}
		
		public void borrarPlaneta (int id) {
			String sql = "DELETE FROM planetas WHERE id = ?";
			
			try(PreparedStatement ps = con.prepareStatement(sql)){
				ps.setInt(1, id);
				
				int filas = ps.executeUpdate();
				if(filas==0) {
					System.out.println("No existe ningun planeta con ese id " + id);
				}else {
					System.out.println("Filas borradas: " + filas);
				}
			}catch(SQLException e) {
				System.out.println("Error al borrar: " + e.getMessage());
			}
		}
		
		public void consultarPlaneta (String nombre) {
	
			String sql = "SELECT * FROM planetas WHERE name = ? ";
			
			try(PreparedStatement ps = con.prepareStatement(sql)){
				ps.setString(1, nombre);
				
				try(ResultSet rs=ps.executeQuery()){
					boolean encontrado=false;
					while(rs.next()) {
						encontrado=true;
						System.out.println("id: " + rs.getInt("id"));
						System.out.println("nombre: " + rs.getString("name"));
						System.out.println("tipo: " + rs.getString("type"));
						System.out.println("tamaño: " + rs.getDouble("size"));
						System.out.println("anillos: " + (rs.getInt("has_rings")  == 1 ? "Sí" : "No"));
						System.out.println("fecha: " + rs.getString("discovered_date"));
						System.out.println("---------------------------------------");
					}
					
					if(!encontrado) {
						System.out.println("No existe ningún planeta llamado " + nombre);
					}
				}
			}catch(SQLException e) {
				System.out.println("Error al consultar: " + e.getMessage());
			}
		}
	}


