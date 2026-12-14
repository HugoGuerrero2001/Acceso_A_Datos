package dam.Tienda;
import jakarta.persistence.*;
import java.time.*;

@Entity
@Table(name="Pedido")
public class Pedido {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private Long id;
	
	@Column(name = "fecha", nullable = false)
	private LocalDate fecha;
	
	@Column(name = "producto", nullable = false)
	private String producto;
	
	@Column(name = "importe", nullable = false)
	private double importe;

	public Pedido() {}

	public Pedido(LocalDate fecha, String producto, double importe) {
		this.fecha = fecha;
		this.producto = producto;
		this.importe = importe;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public String getProducto() {
		return producto;
	}

	public void setProducto(String producto) {
		this.producto = producto;
	}

	public double getImporte() {
		return importe;
	}

	public void setImporte(double importe) {
		this.importe = importe;
	}

	@Override
	public String toString() {
		return "Pedido [id=" + id + ", fecha=" + fecha + ", producto=" + producto + ", importe=" + importe + "]";
	}

	
	
	

	
	
	
}
