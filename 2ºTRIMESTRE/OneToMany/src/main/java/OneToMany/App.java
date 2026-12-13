package OneToMany;

import java.util.*;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.Scanner;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import sun.jvm.hotspot.tools.SysPropsDumper;

public class App {

	private static final Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		
		
		/*MENU + validaciones ej: 1234AB que tenga el formato o la fecha YYYY-mm-dd
		 * 
		System.out.println("1. Insertar coche nuevo...");
		System.out.println("2. Asignar nueva repación a vehículo por matrícula");
		System.out.println("3. Buscar Coche por matrícula y listado de reparaciones");
		System.out.println("4. Mostrar todos los vehiculos en la bbdd");
		System.out.println("5. Salir");*/
		
		
		/*MÁS DE UN CINCO
		 * 
		-Control de duplicados, ej: matrícula (por SELECT)
		-Borrar por id o por matrícula (con query de select)
		-Modificar x (color), tengo que tener el objeto seleccionado de Hibernate, 
		necesito una query de select o un find, dependiendo si es un id(find) y si es matricula(query select)
		*/
		
		EntityTransaction tx = null;
		
		try(EntityManager em = HibernateUtils.getEntityManagerFactory().createEntityManager()){
			
			//Insertamos el coche
			//En la vista hay q comprobar el formato y q no este duplicado
			Coche c1 = new Coche ("1234NK");
			
			tx = em.getTransaction();
			tx.begin();
			em.persist(c1);
			tx.commit();
			
			em.close();
			
			//Insertar una reparacion al coche
			List<Coche> lc2 = 
				em.createQuery("SELECT c FROM Coche c WHERE c.matricula=:m1", Coche.class)
				.setParameter("m1", "1234NK")
				.getResultList();
			
			//Crear la reparacion
			Reparaciones rep1 = new Reparaciones(LocalDate.now(), "Cambio de limpias");
			Reparaciones rep2 = new Reparaciones(LocalDate.parse("2026-11-11"), "Cambio de pastillas de freno");
			        
			em.persist(rep1);
			tx.commit();
			
			if(!lc2.isEmpty()) {
				for (Coche coche : lc2) {
					tx = em.getTransaction();
					tx.begin();
					coche.getRep().add(rep1);
					coche.getRep().add(rep2);
					coche.setColor("Azul");
					tx.commit();
					
				}
			}
			
			//Borrar con find
			Reparaciones rep4 = em.find(Reparaciones.class, 2L);
			if(!lc2.isEmpty()) {
				for (Coche coche : lc2) {
					tx=em.getTransaction();
					tx.begin();
					coche.getRep().remove(1); //Indico la posición en la lista
					tx.commit();	
				}
			}
			
			//Borrar una reparacion por posicion en la lista
			if(!lc2.isEmpty()) {
				for (Coche coche : lc2) {
					tx=em.getTransaction();
					tx.begin();
					coche.getRep().remove(1); //Indico la posición en la lista
					tx.commit();	
				}
			}
			
			//Buscar coche id = 1 y listar reparaciones
			Coche c4 = em.find(Coche.class, 1L);
			System.out.println("Coche: " + c4.toString());
			
			for (Reparaciones reparacion : c4.getRep()) {
				System.out.println("Reparaciones: " + reparacion.toString());
			}
			
			
			
		}catch(Exception e) {
			System.err.println("Error en la BD: " + e.getMessage());
		}
		

		
	}
}
