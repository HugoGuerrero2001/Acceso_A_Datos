package dam;

import java.util.*;

public class Modelo {

	/*
	 * Definir un modelo de datos que se va a persistir en el fichero
	 * 
	 * Modelo del fichero: id;nombre;dni
	 * 
	 */
	
	
	// Atributos
	private int id;
	private String nombre;
	private String dni;
	
	
	// ArrayList para almacenar el fichero
	ArrayList<Modelo> lmodelo= new ArrayList<Modelo>();
	
	
	// Constructor vacío
	public Modelo() {}
	
	
	// Constructor
	public Modelo(int id, String nombre, String dni) {
		this.id = id;
		this.nombre = nombre;
		this.dni = dni;
	}
	
	
	// Insertar al ArrayList+
	public void insertaRegistro (int id, String nombre, String dni) {
		Modelo ml=new Modelo(id,nombre,dni);
		lmodelo.add(ml);
	}
	
	
	public void escribirModelo() {
		for (Modelo lm: lmodelo) {
			lm.toString();
		}
	}
	
	
	// Getters y Setters
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getDni() {
		return dni;
	}
	public void setDni(String dni) {
		this.dni = dni;
	}
	
	
	@Override
	public String toString() {
		return "ID: " + id + ";" + " Nombre: " + nombre + ";" + " DNI: "+ dni + ";";
	}
	
	
	
}
