package dam.Tienda;
import java.util.*;
import jakarta.persistence.*;

@Entity
@Table(name = "cliente")
public class Cliente {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private Long id;
	
    @Column(name = "dni", nullable = false, unique = true) // Obligatorio y SIN REPETIR
    private String dni;

    @Column(name = "nombre", nullable = false) // Obligatorio
    private String nombre;

    @Column(name = "email") // Sin nullable = false: puede quedarse vacío
    private String email;
    
    // UN cliente tiene MUCHOS pedidos
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY) // Lo que le pase al cliente les pasa a sus pedidos
    @JoinColumn(name = "cliente_id", nullable = false) // Crea la columna cliente_id en la tabla pedido
    private List<Pedido> pedidos = new ArrayList<>(); // La lista empieza vacía pero creada
    
    public Cliente() {}

    

	public Cliente(String dni, String nombre, String email) {
		this.dni = dni;
		this.nombre = nombre;
		this.email = email;
	}



	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public List<Pedido> getPedidos() {
		return pedidos;
	}

	public void setPedidos(List<Pedido> pedidos) {
		this.pedidos = pedidos;
	}

	@Override
	public String toString() {
		return "Cliente [id=" + id + ", dni=" + dni + ", nombre=" + nombre + ", email=" + email + ", pedidos=" + pedidos
				+ "]";
	}
	
	
    
}
