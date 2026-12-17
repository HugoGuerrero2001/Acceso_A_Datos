package dam.Biblioteca;
import jakarta.persistence.*;
import java.util.*;
import java.time.*;

public class Controlador {

	private EntityManager em;
	
	public Controlador() {
		em=HibernateUtils.getEntityManagerFactory().createEntityManager();
	}
	public void cerrar() {
		em.close();
		HibernateUtils.shutdown();
	}
	
	public void insertarSocio(String carnet, String nombre, String telefono) {
		if(buscarPorCarnet(carnet)!=null) {
			System.out.println("Ya existe un socio con ese carnet");
			return;
		}
		Socio s = new Socio(carnet,nombre,telefono);
		EntityTransaction tx = em.getTransaction();
		try {
			tx.begin();
			em.persist(s);
			tx.commit();
			System.out.println("Socio guardado correctamente: " + s.getId());
		}catch(PersistenceException e) {
			if(tx.isActive()) {
				tx.rollback();
			}
			System.out.println("Error insertarSocio: " + e.getMessage());
		}
	}
	
	public Socio buscarPorCarnet (String carnet) {
		List <Socio> lista = em.createQuery("SELECT s FROM Socio s WHERE s.carnet = :d",Socio.class)
				.setParameter("d", carnet)
				.getResultList();
		return lista.isEmpty() ? null : lista.get(0); //si es empty saca null, si no el socio
	}
	
	public Socio buscarPorId (Long id) {
		List <Socio> lista = em.createQuery("SELECT s FROM Socio s WHERE s.id = :d",Socio.class)
				.setParameter("d", id)
				.getResultList();
		return lista.isEmpty() ? null : lista.get(0); //si es empty saca null, si no el socio
	}
	
	public void añadirPrestamo(String carnet,String titulo,LocalDate fecha, int dias) {
		Socio s = buscarPorCarnet(carnet);
		if (s == null) {
			System.out.println("No existe ningún socio con ese carnet");
			return;
		}
		EntityTransaction tx = em.getTransaction();
		try {
			tx.begin();
			Prestamo p = new Prestamo(titulo,fecha,dias);
			s.getPrestamos().add(p);
			tx.commit();
			System.out.println("Préstamo añadido al socio: " + carnet);
		}catch(PersistenceException e) {
			if(tx.isActive()) {
				tx.rollback();
			}
			System.out.println("Error al añadirPrestamo: " + e.getMessage());
		}
	}
	
	public void listarPrestamos(Socio s) {
		if(s.getPrestamos().isEmpty()) {
			System.out.println("Este socio no tiene préstamos");
			return;
		}
		for (Prestamo p : s.getPrestamos()) {
			System.out.println(" " + p);
		}
	}
	
	public void mostrarSocioYPrestamos(String carnet) {
		Socio s = buscarPorCarnet(carnet);
		if(s == null) {
			System.out.println("No existe ese carnet: " + carnet);
			return;
		}
		System.out.println(s);
		listarPrestamos(s);
		
	}
	
	public void listarSocios () {
		List<Socio> lista = em.createQuery("SELECT s FROM Socio s", Socio.class)
				.getResultList();
		if(lista.isEmpty()) {
			System.out.println("No hay socios");
			return;
		}
		for (Socio s : lista) {
			System.out.println(s);
		}
	}
	
	public void borrarSocio(String carnet) {
		Socio s = buscarPorCarnet(carnet);
		if(s == null) {
			System.out.println("No existe ese socio con ese carnet");
			return;
		}
		EntityTransaction tx = em.getTransaction();
		try {
			tx.begin();
			em.remove(s);
			tx.commit();
			System.out.println("Socio borrado");
		}catch(PersistenceException e) {
			if (tx.isActive()) {
				tx.rollback();
			}
			System.out.println("Error al borrarSocio: " + e.getMessage());
		}
	}
	
	public void borrarSocioId(Long id) {
		Socio s = buscarPorId(id);
		if(s == null) {
			System.out.println("No existe ese socio con ese carnet");
			return;
		}
		EntityTransaction tx = em.getTransaction();
		try {
			tx.begin();
			em.remove(s);
			tx.commit();
			System.out.println("Socio borrado");
		}catch(PersistenceException e) {
			if (tx.isActive()) {
				tx.rollback();
			}
			System.out.println("Error al borrarSocio: " + e.getMessage());
		}
	}
	
	public void borrarPrestamo (String carnet, int pos) {
		Socio s = buscarPorCarnet(carnet);
		if (s == null) {
			System.out.println("No existe ese socio con ese carnet");
			return;
		}
		if (pos < 0 || pos >= s.getPrestamos().size()) {
			System.out.println("Posición NO válida");
			return;
		}
		EntityTransaction tx = em.getTransaction();
		try {
			tx.begin();
			s.getPrestamos().remove(pos);
			tx.commit();
		}catch(PersistenceException e) {
			if (tx.isActive()) {
				tx.rollback();
			}
			System.out.println("Error al borrarPrestamo: " + e.getMessage());
		}
	}
	
	public void modificarSocio (String carnet, String nuevoTelefono) {
		Socio s = buscarPorCarnet(carnet);
		if (s == null) {
			System.out.println("No existe ese socio con ese carnet");
			return;
		}
		EntityTransaction tx = em.getTransaction();
		try {
			tx.begin();
			s.setTelefono(nuevoTelefono);
			tx.commit();
			System.out.println("Teléfono cambiado correctamente");
		}catch(PersistenceException e) {
			if(tx.isActive()) {
				tx.rollback();
			}
			System.out.println("Error al modificarSocio: " + e.getMessage());
		}

	}
	
	public void ampliarDias(String carnet, int pos, int diasExtra) {
	    Socio s = buscarPorCarnet(carnet); // 1. Buscamos el socio
	    if (s == null) { System.out.println("No existe ningún socio con ese carnet"); return; }
	    if (pos < 0 || pos >= s.getPrestamos().size()) { System.out.println("Posición no válida"); return; } // 2. ¿Existe la posición?

	    EntityTransaction tx = em.getTransaction();
	    try {
	        tx.begin();
	        Prestamo p = s.getPrestamos().get(pos); // 3. Cogemos el préstamo de esa posición
	        p.setDias(p.getDias() + diasExtra); // 4. Los que tenía + los nuevos
	        tx.commit(); // 5. UPDATE automático
	        System.out.println("Préstamo ampliado. Ahora tiene " + p.getDias() + " días");
	    } catch (PersistenceException e) {
	        if (tx.isActive()) tx.rollback();
	        System.out.println("Error al ampliar: " + e.getMessage());
	    }
	}
}
