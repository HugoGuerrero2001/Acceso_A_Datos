package dam.Tienda;
import jakarta.persistence.*;

public class Controlador {

	private EntityManager em;
	
	public Controlador() {
		em=HibernateUtils.getEntityManagerFactory().createEntityManager();
	}
	
	public void cerrar() {
		em.close();
		HibernateUtils.shutdown();
	}
	
	public void insertarCliente(String dni,String nombre,String email) {
		Cliente c = new Cliente(dni,nombre,email); //Creamos el cliente
		EntityTransaction tx = em.getTransaction();
		
		try {
			tx.begin(); //Empieza
			em.persist(c); //Guarda el cliente
			tx.commit(); //Aquí se hace el INSERT de verdad
			System.out.println("Cliente guardado con id: " + c.getId());
		}catch(PersistenceException e) {
			if(tx.isActive()) tx.rollback();
			System.out.println("Error al insertarCliente: " + e.getMessage());
		}
	}
}
