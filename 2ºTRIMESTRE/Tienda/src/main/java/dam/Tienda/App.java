package dam.Tienda;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	 
    	    Controlador c = new Controlador();
    	    c.insertarCliente("12345678A", "Hugo", "hugo@gmail.com");
    	    c.cerrar();
    }
}
