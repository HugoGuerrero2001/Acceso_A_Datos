package dam.hibernate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table (name="Alumno")
public class Alumno {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id; // refactorizar a LONG
	
	@Column(name ="nombre", length = 256, nullable = false)
	private String nombre;
	
	@Column(name="numEstudiante", nullable=false, unique = true)
	private int numEstudiante;
	
	@Column(name="precioMatricula", columnDefinition="DECIMAL(10,2) DEFAULT 0.0")
	private double precioMatricula;

	// Constructores (necesita el default vacio)
	public Alumno(String nombre, int numEstudiante, double precioMatricula) {
		this.nombre = nombre;
		this.numEstudiante = numEstudiante;
		this.precioMatricula = precioMatricula;
	}
	
	public Alumno() {}


	@Override
	public String toString() {
		return "Alumno [id=" + id + ", nombre=" + nombre + ", numEstudiante=" + numEstudiante + ", precioMatricula="
				+ precioMatricula + "]";
	}
	
}
