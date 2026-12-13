package OneToMany;

import java.util.ArrayList;
import java.util.*;

import jakarta.persistence.*;

@Entity
@Table (name = "coche")
public class Coche {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private Long id;
	
	@Column (name = "matricula", nullable = false, unique = true)
	private String matricula;
	
	@Column
	private String color;

	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
	@JoinColumn(name = "coche_id", nullable = false) //importante ponerle false
	private List<Reparaciones> rep = new ArrayList <Reparaciones>();
	
	public Coche() {}
	
	public Coche (String matricula) {
		this.matricula = matricula;
	}

	public Long getId() {return id;}

	public void setId(Long id) { this.id = id;}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public String getMatricula() { return matricula;}

	public void setMatricula(String matricula) { this.matricula = matricula;}

	public List<Reparaciones> getRep() { return rep;}

	public void setRep(Reparaciones rep) {
		if(rep!=null) {
			this.rep.add(rep);
		}	
	}

	@Override
	public String toString() {
		return "Coche [id=" + id + ", matricula=" + matricula + "]";
	}
	
	
	
	
}
