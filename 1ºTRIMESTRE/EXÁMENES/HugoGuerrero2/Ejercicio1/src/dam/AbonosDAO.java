package dam;

import java.util.*;
import java.sql.*;
import java.io.*;

public class AbonosDAO {
	
	private Connection con = null;
	private String gestorDB="";
	
	//Conectar
	public void conectar() {
		Properties p=new Properties();
		
		try(FileInputStream fs = new FileInputStream("datos.ini")){
			p.load(fs);
		}catch(IOException e) {
			System.out.println("Error: no se encuentra el fichero: " + e.getMessage());
			return;
		}
		
		gestorDB=p.getProperty("db.activo","").toLowerCase().trim();
		
		String user = p.getProperty(gestorDB + ".user","");
		String password = p.getProperty(gestorDB + ".password",""); 
		String database = p.getProperty(gestorDB + ".database","");
		String url = p.getProperty(gestorDB + ".url","");
		String driver = p.getProperty(gestorDB + ".driver","");
		
		if(driver.isEmpty()) {
			System.out.println("Driver vacío en fichero de configuración");
			return;
		}
		
		try {
			Class.forName(driver);
		}catch(ClassNotFoundException e) {
			System.out.println("Libreria no encontrada: " + e.getMessage());
			return;
		}
		
		try {
			String sConexion;
			if(gestorDB.equals("sqlite")) {
				sConexion=url+database;
				con = DriverManager.getConnection(sConexion);
			}else {
				System.out.println("Gestor no soportado: " + gestorDB);
				return;
			}
			System.out.println("Conectado correctamente a: " + sConexion);
		}catch(SQLException e) {
			System.out.println("Error al conectar con la bbdd: " + e.getMessage());
		}
		
	}
	
	//Está conectado??
	public boolean estaConectado() {
		return con !=null;
	}
	
	//Cerrar conexión
	public void cerrarConexion() {
		try {
			if(con!=null) {
				con.close();
				System.out.println("Conexión cerrada");
			}
		}catch(SQLException e) {
			System.out.println("Error al cerrar conexión: " + e.getMessage());
		}
	}
	
	public void crearTabla() {
	
		String sql = "CREATE TABLE IF NOT EXISTS abonos ("
				+ "id INTEGER PRIMARY KEY AUTOINCREMENT,"
				+ "codigo_abono TEXT NOT NULL UNIQUE,"
				+ "correo TEXT NOT NULL,"
				+ "fecha_alta TEXT DEFAULT CURRENT_TIMESTAMP,"
				+ "fecha_renovacion TEXT DEFAULT CURRENT_TIMESTAMP,"
				+ "precio REAL NOT NULL DEFAULT 100.0"
				+ ")";
		
		try(Statement st = con.createStatement()){
			st.executeUpdate(sql);
			System.out.println("Tabla creada correctamente");
		}catch(SQLException e) {
			System.out.println("Error al crear la tabla: " + e.getMessage());
		}
	}
	
	public void insertarAbono(String codigo_abono, String correo, double precio) {
		
		String sql = "INSERT INTO abonos (codigo_abono, correo, precio)" + "VALUES (?,?,?)";
		
		try(PreparedStatement ps = con.prepareStatement(sql)){
			ps.setString(1, codigo_abono);
			ps.setString(2, correo);
			ps.setDouble(3, precio);
			
			int filas = ps.executeUpdate();
			System.out.println("Filas insertadas: " + filas);
		}catch(SQLException e) {
			System.out.println("Error al insertar: " + e.getMessage());
		}
	}
	
	public void buscarAbono(String codigo) {
		
		String sql = "SELECT * FROM abonos WHERE codigo_abono = ?";
		
		try(PreparedStatement ps = con.prepareStatement(sql)){
			ps.setString(1, codigo);
			try(ResultSet rs = ps.executeQuery()){
				boolean enc= false;
				while(rs.next()) {
					enc=true;
					System.out.println("id: " + rs.getInt("id"));
					System.out.println("Código abono: " + rs.getString("codigo_abono"));
					System.out.println("Correo: " + rs.getString("correo"));
					System.out.println("Fecha alta: " + rs.getString("fecha_alta"));
					System.out.println("Fecha renovación: " + rs.getString("fecha_renovacion"));
					System.out.println("Precio: " + rs.getDouble("precio"));
				}
				if(!enc) {
					System.out.println("No existe ningún abono con ese código: " + codigo);
				}
			}
		}catch(SQLException e) {
			System.out.println("Error al buscar: " + e.getMessage());
		}
	}
	
	public void actualizarPrecio(int id, double nuevoPrecio) {
		String sql= "UPDATE abonos SET precio=? WHERE id=?";
		
		try(PreparedStatement ps = con.prepareStatement(sql)){
			ps.setDouble(1, nuevoPrecio);
			ps.setInt(2, id);
			
			
			int filas=ps.executeUpdate();
			if(filas==0) {
				System.out.println("No existe ningún abono con ese id");
			}else {
				System.out.println("Filas modificadas: " + filas);
			}
		}catch(SQLException e) {
			System.out.println("Error al modificar: " + e.getMessage());
		}
	}
	
	public void borrarAbono(String codigo) {
		String sql = "DELETE FROM abonos WHERE codigo_abono=?";
		
		try(PreparedStatement ps = con.prepareStatement(sql)){
			ps.setString(1, codigo);
			
			int filas=ps.executeUpdate();
			if (filas==0) {
				System.out.println("No existe ningún abono con ese código");
			}else {
				System.out.println("Filas modificadas: " + filas);
			}
		}catch(SQLException e) {
			System.out.println("Error al borrar: " + e.getMessage());
		}
	}
	
	public void listar() {
		String sql = "SELECT * FROM abonos";
		
		try(PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()){
			System.out.println();
			System.out.println("ID | CÓDIGO | CORREO | FECHA ALTA | FECHA RENOVACIÓN | PRECIO");
			
			while(rs.next()) {
				int id= rs.getInt("id");
				String codigo = rs.getString("codigo_abono");
				String correo = rs.getString("correo");
				String fecha_alta = rs.getString("fecha_alta");
				String fecha_renovacion = rs.getString("fecha_renovacion");
				Double precio = rs.getDouble("precio");
				
				System.out.println(id + "|" + codigo + "|" + correo + "|" + fecha_alta + "|" + fecha_renovacion + "|" + precio);
				
			}
		}catch(SQLException e) {
			System.out.println("Error al listar: " + e.getMessage());
		}	
	}
	
	public boolean existeAbono(int id) {
		String sql = "SELECT codigo_abono FROM abonos WHERE codigo_abono=?";
		try(PreparedStatement ps = con.prepareStatement(sql)){
			ps.setInt(1, id);
			
			try(ResultSet rs = ps.executeQuery()){
				return rs.next();
			}
		}catch(SQLException e) {
			System.out.println("Error al comprobar pedido: " + e.getMessage());
			return false;
		}
	}
	
	public boolean existeAbono1(String codigo) {
		String sql = "SELECT codigo_abono FROM abonos WHERE codigo_abono=?";
		try(PreparedStatement ps = con.prepareStatement(sql)){
			ps.setString(1, codigo);
			
			try(ResultSet rs = ps.executeQuery()){
				return rs.next();
			}
		}catch(SQLException e) {
			System.out.println("Error al comprobar pedido: " + e.getMessage());
			return false;
		}
	}

}
