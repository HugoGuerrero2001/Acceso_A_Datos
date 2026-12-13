package dam;

import java.util.*;
import java.time.*;
public class Modelo {

	
	private String dni;
	private String nombre;
	private float nota;
	private LocalDate fechaMatricula;
	
	public Modelo(String dni, String nombre, float nota, LocalDate fechaMatricula) {
		super();
		this.dni = dni;
		this.nombre = nombre;
		this.nota = nota;
		this.fechaMatricula = fechaMatricula;
	}
	
	public String getDni() {
		return dni;
	}
	public void setDni(String dni) {
		this.dni = dni;
	}
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public float getNota() {
		return nota;
	}
	public void setNota(float nota) {
		this.nota = nota;
	}
	
	public LocalDate getFechaMatricula() {
		return fechaMatricula;
	}
	public void setFechaMatricula(LocalDate fechaMatricula) {
		this.fechaMatricula = fechaMatricula;
	}

	@Override
	public String toString() {
		return "Modelo [dni=" + dni + ", nombre=" + nombre + ", nota=" + nota + ", fechaMatricula=" + fechaMatricula
				+ "]";
	}

	
	
	
	
}
