package dam;
import dam.Controlador;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		if(args.length==0) {
			System.out.println("Debes pasar un argumento: la ruta a listar");
			return;
		}
		for (String s : args) {
			System.out.println(s);
		}
		
		//String ruta=args[0];
	
		//String ruta=args[0]
		
		Controlador c=new Controlador();
		
		//RUN CONFIGURATIONS (Hay que ejecutar previamente para que funcione)
		//hay dos argumentos, 0y1
		c.listarArchivosyCarpetas(args[0],0); 
		
		
	}

}
