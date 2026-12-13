package Hibernate2.Hibernate2;

import java.util.List;

import jakarta.persistence.*;

public class Controlador {

	private EntityManager em = null;

	public Controlador() {
		try {
			em = HibernateUtils.getEntityManagerFactory().createEntityManager();
		} catch (IllegalStateException e) {
			System.out.println("Error en el EntityManager: " + e.getMessage());
		}
	}

	public void cerrarEntity() {
		em.close();
	}

	public void insertar(String email, String password, String nombreCompleto, String direccion) {

		EntityTransaction tx = em.getTransaction();

		Usuario u = new Usuario(email, password);
		Perfil p = new Perfil(nombreCompleto, direccion, u);

		try {
			tx.begin();
			em.persist(p);
			tx.commit();
		} catch (PersistenceException e) {
			if (tx.isActive()) tx.rollback();
			System.out.println("Error al insertar: " + e.getMessage());
		}
	}

	public void listarUsuarios() {

		List<Perfil> lista = em.createQuery("SELECT p FROM Perfil p", Perfil.class).getResultList();

		if (lista.isEmpty()) {
			System.out.println("No existen usuarios");
			return;
		}

		for (Perfil p : lista) {
			System.out.println(p.toString());
		}
	}

	// Buscar usuario y recuperar el perfil
	public void buscarUsuario() {
		Usuario u1 = em.find(Usuario.class, 1L);

		if (u1 != null) {
			System.out.println("Usuario: " + u1.toString());
			System.out.println("Recupero el perfil de usuario");
			System.out.println("Perfil de usuario: " + u1.getPerfil().toString());
		} else {
			System.out.println("Usuario no encontrado");
		}
	}

	// Buscar por email
	public void buscarPorEmail() {
		List<Usuario> u2 = em.createQuery("SELECT u FROM Usuario u WHERE u.email = :m1", Usuario.class)
				.setParameter("m1", "user2@user2.com")
				.getResultList();

		if (!u2.isEmpty()) {
			System.out.println("Usuario: " + u2.get(0).toString());
		} else {
			System.out.println("Usuario no encontrado");
		}
	}

	// Actualizar usuario para ponerle un perfil
	public void asignarPerfil() {
		Usuario u3 = em.find(Usuario.class, 2L);

		if (u3 == null) {
			System.out.println("Usuario no encontrado");
			return;
		}

		EntityTransaction tx = em.getTransaction();
		try {
			tx.begin();

			Perfil p = new Perfil();
			p.setNombreCompleto("Anja");
			
			em.persist(p);
			u3.setPerfil(p);

			tx.commit();
			System.out.println("Perfil asignado");
		} catch (PersistenceException e) {
			if (tx.isActive()) tx.rollback();
			System.out.println("Error al asignar perfil: " + e.getMessage());
		}
	}
}