package dam.Biblioteca;

import jakarta.persistence.*;
import java.util.*;

@Entity
@Table(name = "Socio")
public class Socio {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "carnet", nullable = false, unique=true)
	private String carnet;
	
	@Column(name = "nombre", nullable = false)
	private String nombre;
	
	@Column(name = "telefono", nullable = false)
	private String telefono;
	
	@OneToMany(cascade=CascadeType.ALL, orphanRemoval = true, fetch=FetchType.LAZY)
	@JoinColumn(name = "socio_id", nullable = false)
	List<Prestamo> prestamos = new ArrayList<>();

	public Socio() {}

	public Socio(String carnet, String nombre, String telefono) {
		this.carnet = carnet;
		this.nombre = nombre;
		this.telefono = telefono;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCarnet() {
		return carnet;
	}

	public void setCarnet(String carnet) {
		this.carnet = carnet;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public List<Prestamo> getPrestamos() {
		return prestamos;
	}

	public void setPrestamos(List<Prestamo> prestamos) {
		this.prestamos = prestamos;
	}

	@Override
	public String toString() {
		return "Socio [id=" + id + ", carnet=" + carnet + ", nombre=" + nombre + ", telefono=" + telefono
				+ ", prestamos=" + prestamos + "]";
	}

	

	
	}
	
	
	
	
	
	

