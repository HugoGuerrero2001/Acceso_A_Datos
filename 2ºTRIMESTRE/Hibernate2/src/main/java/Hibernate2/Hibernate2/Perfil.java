package Hibernate2.Hibernate2;

import jakarta.persistence.*;

@Entity
@Table(name="Perfil")
public class Perfil {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private long id;
	
	@Column(name = "nombreCompleto", nullable = false)
	private String nombreCompleto;
	
	@Column(name = "direccion", nullable = false)
	private String direccion;
	


	// CONSTRUCTORES
	public Perfil(String nombreCompleto, String direccion, Usuario usuario) {
		super();
		this.nombreCompleto = nombreCompleto;
		this.direccion = direccion;
	
	}
	

	public Perfil() {
		super();
	}

	// GETTERS Y SETTERS
	public long getId() { return id; }

	public void setId(long id) { this.id = id; }

	public String getNombreCompleto() { 
		return nombreCompleto; 
	}

	public void setNombreCompleto(String nombreCompleto) {
		this.nombreCompleto = nombreCompleto;
	}

	public String getDireccion() {return direccion; }

	public void setDireccion(String direccion) { this.direccion = direccion; }


	@Override
	public String toString() {
		return "Perfil [id=" + id + ", nombreCompleto=" + nombreCompleto + ", direccion=" + direccion + "]";
	}


	
	
	
	
	
}
