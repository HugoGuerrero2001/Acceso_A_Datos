package dam;
import java.sql.*;
import java.util.*;
import java.io.*;

public class DAO {
	private Connection con = null;
	private String gestorBD="";
	
	public void conectarBD() {
		Properties p = new Properties();
		try(FileInputStream fs = new FileInputStream("datos.ini")){
			p.load(fs);
		}catch(IOException e) {
			System.out.println("No se encuentra el fichero de configuración " + e.getMessage());
			return;
		}
		gestorBD = p.getProperty("db.activo","").toLowerCase().trim();
		String user = p.getProperty(gestorBD + ".user","");
		String password = p.getProperty(gestorBD + ".password",""); 
		String driver = p.getProperty(gestorBD + ".driver","");
		String database = p.getProperty(gestorBD + ".database","");
		String url = p.getProperty(gestorBD + ".url","");
		String ip = p.getProperty(gestorBD + ".ip","");
		String port = p.getProperty(gestorBD + ".port","");
		
		if (driver.isEmpty()) {
			System.out.println("Driver vacío en fichero");
			return;
		}
		
		try {
			Class.forName(driver);
		}catch(ClassNotFoundException e) {
			System.out.println("Librería no encontrada");
			return;
		}
		
		try {
			String sConexion;
			if(gestorBD.equals("sqlite")) {
				sConexion=url+database;
				con=DriverManager.getConnection(sConexion);
			}else if (gestorBD.equals("postgresql")) {
				sConexion = url + ip + ":" + port + "/" + database;
				con=DriverManager.getConnection(sConexion,user,password);
			}else {
				System.out.println("Gestor no soportado: " + gestorBD);
				return;
			}
			System.out.println("Conectado correctamente a: " + sConexion);
		}catch(SQLException e) {
			System.out.println("Error al conectar " + e.getMessage());
		}
		
	}
	
	public boolean estaConectado() {
		return con !=null;
	}
	
	public void cerrarConexion() {
		try {
			if(con!=null) {
				con.close();
				System.out.println("Conexión cerrada");
			}
		}catch(SQLException e) {
			System.out.println("Error al cerrar la conexión: " + e.getMessage());
		}
	}
	
	public void crearTabla() {
		String id;
		String fecha_pedido;
		if(gestorBD.equals("postgresql")) {
			id = "id SERIAL PRIMARY KEY,";
			fecha_pedido = "fecha_pedido TIMESTAMP DEFAULT CURRENT_TIMESTAMP";
		}else {
			id = "id INTEGER PRIMARY KEY AUTOINCREMENT,";
			fecha_pedido = "fecha_pedido TEXT DEFAULT CURRENT_TIMESTAMP";
		}
		
		String sql = "CREATE TABLE IF NOT EXISTS pedidos (" 
				+ id 
				+ "numero_pedido TEXT NOT NULL UNIQUE," 
				+ "nombre_cliente TEXT NOT NULL,"
				+ "importe REAL NOT NULL, "
				+ fecha_pedido 
				+ " )";
		
		try(Statement st = con.createStatement()){
			//st.executeUpdate("DROP TABLE IF EXISTS pedidos");
			st.executeUpdate(sql);
			System.out.println("Tabla creada correctamente");
		}catch(SQLException e) {
			System.out.println("Error al crear la tabla: " + e.getMessage());
		}
	}
	
	public void insertar(String num_pedido, String nombre_cliente, Float importe) {
		String sql = "INSERT INTO pedidos (numero_pedido, nombre_cliente, importe)" + "VALUES (?,?,?)";
		
		try(PreparedStatement ps = con.prepareStatement(sql)){
			ps.setString(1, num_pedido);
			ps.setString(2, nombre_cliente);
			ps.setDouble(3, importe);
			
			int filas = ps.executeUpdate();
			System.out.println("Filas insertadas: " + filas);
				
			}catch(SQLException e) {
				System.out.println("Error al insertar: " + e.getMessage());
		}
	}
	
	public void listar() {
		String sql = "SELECT * FROM pedidos";
		
		try(PreparedStatement ps = con.prepareStatement(sql);
			ResultSet rs = ps.executeQuery()){
				System.out.println("ID | NUM_PEDIDO | NOMBRE CLIENTE | IMPORTE | FECHA PEDIDO");
				while(rs.next()) {
					int id = rs.getInt("id");
					String num = rs.getString("numero_pedido");
					String nombre = rs.getString("nombre_cliente");
					Double importe = rs.getDouble("importe");
					String fecha = rs.getString("fecha_pedido");
					
					System.out.println(id + "|" + num +  "|" + nombre + "|" + importe + "|" + fecha);
				}
		}catch(SQLException e) {
			System.out.println("Error al listar: " + e.getMessage());
		}
	}
	
	public void modificar (String numero, float importe) {
		String sql = "UPDATE pedidos SET importe = ? WHERE numero_pedido = ?";
		
		try(PreparedStatement ps = con.prepareStatement(sql)){
			ps.setDouble(1, importe);
			ps.setString(2, numero);
			
			int filas=ps.executeUpdate();
			if(filas==0) {
				System.out.println("No existe ningún pedido con ese número " + numero);
			}else {
				System.out.println("Filas modificadas: " + filas);
			}
		}catch(SQLException e) {
			System.out.println("Error al modificar: " + e.getMessage());
		}
	}
	
	public void borrar(String numero) {
		String sql = "DELETE FROM pedidos WHERE numero_pedido = ?";
		
		try(PreparedStatement ps = con.prepareStatement(sql)){
			ps.setString(1, numero);
			
			int filas=ps.executeUpdate();
			if (filas==0) {
				System.out.println("No existe ningún pedido con ese número: " + numero);
			}else {
				System.out.println("Filas borradas: " + filas);
			}
		}catch(SQLException e) {
			System.out.println("Error al borrar: " + e.getMessage());
		}
		
	}
	
	public void buscarPedido(String numero) {
		String sql = "SELECT * FROM pedidos WHERE numero_pedido = ?";
		
		try(PreparedStatement ps = con.prepareStatement(sql)){
			ps.setString(1, numero);
			
			try(ResultSet rs = ps.executeQuery()){
				boolean enc=false;
				while(rs.next()) {
					enc=true;
					System.out.println("id" + rs.getInt("id"));
					System.out.println("Número pedido: " + rs.getString("numero_pedido"));
					System.out.println("Nombre cliente: " + rs.getString("nombre_cliente"));
					System.out.println("Importe: " + rs.getDouble("importe"));
					System.out.println("Fecha pedido: " + rs.getString("fecha_pedido"));
				}
				if(!enc) {
					System.out.println("No existe pedido con ese número: " + numero);
				}
			}
		}catch(SQLException e) {
			System.out.println("Error al buscar pedido: " + e.getMessage());
		}
	}
	
	public boolean existePedido(String numero) {
		String sql = "SELECT numero_pedido FROM pedidos WHERE numero_pedido = ?";
		
		try(PreparedStatement ps = con.prepareStatement(sql)){
			ps.setString(1, numero);
			
			try(ResultSet rs = ps.executeQuery()){
				return rs.next();
			}
			}catch(SQLException e) {
				System.out.println("Error al comprobar pedido: " + e.getMessage());
				return false;
		}
	}
	

}
