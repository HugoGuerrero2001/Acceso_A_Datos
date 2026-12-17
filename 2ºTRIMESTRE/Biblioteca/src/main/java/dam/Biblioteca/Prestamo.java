package dam.Biblioteca;
import jakarta.persistence.*;
import java.util.*;
import java.time.*;

@Entity
@Table(name = "Prestamo")
public class Prestamo {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "titulo", nullable = false)
	private String titulo;
	
	@Column(name = "fecha", nullable = false)
	private LocalDate fecha;
	
	@Column(name = "dias", nullable = false)
	private int dias;
	
	public Prestamo() {}

	public Prestamo(String titulo, LocalDate fecha, int dias) {
		this.titulo = titulo;
		this.fecha = fecha;
		this.dias = dias;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public int getDias() {
		return dias;
	}

	public void setDias(int dias) {
		this.dias = dias;
	}

	@Override
	public String toString() {
		return "Prestamo [id=" + id + ", titulo=" + titulo + ", fecha=" + fecha + ", dias=" + dias + "]";
	}
	
	
	
	
	
}
