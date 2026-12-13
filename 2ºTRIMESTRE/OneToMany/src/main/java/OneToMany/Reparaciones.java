package OneToMany;

import jakarta.persistence.*;
import java.util.*;
import java.time.*;


@Entity
@Table (name = "reparaciones")

public class Reparaciones {

	@Id
	@GeneratedValue (strategy = GenerationType.SEQUENCE)
	private Long id;
	
	@Column (name = "fecha", nullable = false)
	private LocalDate fecha; //Formato YYYY-mm-dd
	
	@Column (name = "descripcion", nullable = false)
	private String descripcion;
	
	
	public Reparaciones() {}
	
	public Reparaciones( LocalDate fecha, String descripcion) {
		this.fecha = fecha;
		this.descripcion = descripcion;
	}


	public Long getId() { return id;}

	public void setId(Long id) { this.id = id;}

	public LocalDate getLocalDate() { return fecha;}


	public void setLocalDate(LocalDate fecha) {
		this.fecha=fecha;;
	}


	public String getDescripcion() {
		return descripcion;
	}


	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	@Override
	public String toString() {
		return "Reparaciones [id=" + id + ", LocalDate=" + fecha + ", descripcion=" + descripcion + "]";
	}
	
	

}
