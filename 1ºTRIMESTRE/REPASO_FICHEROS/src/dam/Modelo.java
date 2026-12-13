package dam;

import java.time.*;
public class Modelo {

	//ATRIBUTOS
	private int id;
	private String nombre;
	private String dni;
	private LocalDate fechaAlta;
	
	
	//CONSTRUCTOR
	public Modelo(int id, String nombre, String dni, LocalDate fechaAlta) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.dni = dni;
		this.fechaAlta = fechaAlta;
	}
	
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
	
	public LocalDate getFechaAlta() {
		return fechaAlta;
	}
	public void setFechaAlta(LocalDate fechaAlta) {
		this.fechaAlta = fechaAlta;
	}

	
	@Override
	public String toString() {
		return "Modelo [id=" + id + ", nombre=" + nombre + ", dni=" + dni + ", fechaAlta=" + fechaAlta + "]";
	}

	

	
	
	
	
}
