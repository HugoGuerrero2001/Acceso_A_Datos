package Hibernate2.Hibernate2;

import jakarta.persistence.*;

@Entity
@Table(name="Usuario")
public class Usuario {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private long id;
	
	@Column(name="email", nullable = false)
	private String email;
	
	@Column(name="password", nullable = false)
	private String password;
	
	// Esta anotacion relaciona las tablas(FK)
	// Un Usuario → Un Perfil (la FK va en la secundaria)
	// Un Usuario puede existir sin Perfil, pero no la reves
	@OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinColumn(name = "perfil_id", nullable=true, unique=true)
	private Perfil perfil = null;
	
	// Constructores
	public Usuario(String email, String password) {
		super();
		this.email = email;
		this.password = password;
		this.perfil = perfil;
	}

	public Usuario() {
		super();
	}

	// Getters y Setters
	public long getId() { return id; }

	public void setId(long id) { this.id = id; }

	public String getEmail() { return email; }

	public void setEmail(String email) { this.email = email; }

	public String getPassword() { return password; }

	public void setPassword(String password) { this.password = password; }
	

	public Perfil getPerfil() {return perfil;}

	public void setPerfil(Perfil perfil) {
		this.perfil = perfil;
	}

	@Override
	public String toString() {
		return "Usuario [id=" + id + ", email=" + email + ", password=" + password + "]";
	}
	
	
	
}
