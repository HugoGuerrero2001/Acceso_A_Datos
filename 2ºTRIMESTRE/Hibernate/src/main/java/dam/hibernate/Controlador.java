package dam.hibernate;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceException;

public class Controlador {

	static EntityManager em = null;
	
	public Controlador() {
		
		try {
			// EntityManager Crea la conexion con BD
			em = HibernateUtil.getEntityManagerFactory().createEntityManager();
			
		} catch (PersistenceException e) {
			System.out.println("Error en el EntityManager " + e.getMessage());
		}
	}
	
	public void cerrarEntity() {
		em.close();
	}
	
	public void insertar(Alumno a) {
		
		//Instancio la transaccion
		 EntityTransaction tx = em.getTransaction();
		 
		 try {
			 tx.begin();
			 em.persist(a);
			 tx.commit();
		 } catch (PersistenceException e) {
			 System.out.println("Error al insertar: " + e.getMessage());
		 }
		
	}
	
	public void buscarPorID(int id) {
		
		Alumno a = em.find(Alumno.class, id);
		System.out.println("Alumno: " + a.toString());
		
	}
	
}
