package dam.hibernate;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceException;

public class Controlador {

	static EntityManager em = null;
	
	public Controlador() {
		
		try {
			// EntityManager Crea la conexion con BD
			em = HibernateUtil.getEntityManagerFactory().createEntityManager();
			
		} 
		catch (IllegalStateException e) {
			System.out.println("Error en el EntityManager " + e.getMessage());
		}catch (PersistenceException e) {
			System.out.println("Error en el EntityManager " + e.getMessage());
		}
	}
	
	public void cerrarEntity() {
		try {
			em.close();
		}catch(IllegalStateException e) {
			System.out.println("Error al cerrar Entity: " + e.getMessage());
		}
		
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
	
	public void buscarPorID(long id) {
		
		Alumno a = em.find(Alumno.class, id);
		
		System.out.println("Alumno con el ID: " + id);
		System.out.println("Alumno: " + a.toString());
		
	}
	
	public void listarAlumnos(double precio) {
		try {
			
			List<Alumno>l = em.createQuery("" 
					+ "SELECT p FROM Alumno p WHERE " 
					+ "p.precioMatricula > :valor", Alumno.class).setParameter("valor", precio).getResultList();
					
			if(l.isEmpty()) {
				System.out.println("Alumnos con precio matrícula mayor que " + precio + " No encontrados");
				
			}
			
			for (Alumno alumno : l) {
				System.out.println(alumno.toString());
			}
			
		}catch(PersistenceException e) {
			System.out.println("Error al listar alumnos: " + e.getMessage());
		}
	}
	
	public void listarTodos() {
	    try {
	        List<Alumno> l = em.createQuery("SELECT a FROM Alumno a", Alumno.class)
	                           .getResultList();

	        if (l.isEmpty()) {
	            System.out.println("No hay alumnos registrados");
	            return;
	        }

	        for (Alumno alumno : l) {
	            System.out.println(alumno.toString());
	        }

	    } catch (PersistenceException e) {
	        System.out.println("Error al listar alumnos: " + e.getMessage());
	    }
	}
	
	public void borrarPorFecha(String fecha) {
		try {
			int num = em.createQuery("" 
					+ "DELETE p FROM Alumno p WHERE " 
					+ "p.fechaAlta < :fecha", Alumno.class).setParameter("valor", fecha).executeUpdate();
			
			System.out.println("Filas borradas: " + num);
			
		}catch(PersistenceException e) {
			System.out.println("Error al borrar: " + e.getMessage());
		}
	}
	
	
	
}
