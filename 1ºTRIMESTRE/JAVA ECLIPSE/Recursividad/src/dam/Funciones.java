package dam;

public class Funciones {

	private static int suma=0;
	
	public int sumarNumeros(int num) {
		
		
		if(num !=0) {
			suma+=num;
		sumarNumeros(num-1);
		
	}
		else
			System.out.println("Suma:" + suma);
		
		return num;
		
	}
	
	public int sumarNum(int num) {
		
		if(num !=0)
			return (num + sumarNum(num-1));
		else
			return 0;
	}
}
