package dam;

import java.time.LocalDate;

public class planetas {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		planetasDAO p = new planetasDAO();
		
		p.conectarBD();
		//p.crearTabla();
		LocalDate f = LocalDate.of(2026, 10, 06);
		String fecha = f.toString();
		p.insertarDatos(1, "Saturno", "Gaseoso", 1000, false, fecha);
		
		p.consultarPlaneta("Saturno");
		p.borrarPlaneta(3);
		
		p.cerrarConexion();
		
	
				
		
	}

}
