package dam.Biblioteca;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import jakarta.persistence.EntityManagerFactory;

public class HibernateUtils {

	private static final SessionFactory sessionFactory; // La "fábrica" de conexiones de Hibernate
    private static final EntityManagerFactory entityManagerFactory; // La misma fábrica, en versión JPA

    static { // Se ejecuta una sola vez, la primera vez que se usa la clase
        try {
            sessionFactory = new Configuration().configure().buildSessionFactory(); // Lee el hibernate.cfg.xml y crea la fábrica
            entityManagerFactory = sessionFactory.unwrap(EntityManagerFactory.class); // La convierte a EntityManagerFactory
        } catch (Exception e) {
            throw new ExceptionInInitializerError("Error al crear SessionFactory: " + e); // Si el cfg está mal, falla aquí
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    public static EntityManagerFactory getEntityManagerFactory() {
        return entityManagerFactory; // ESTE es el que usamos para conectarnos
    }

    public static void shutdown() {
        if (sessionFactory != null) sessionFactory.close(); // Cierra la fábrica al salir del programa
    }
}





	

