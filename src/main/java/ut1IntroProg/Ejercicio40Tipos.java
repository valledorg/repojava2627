package ut1IntroProg;

public class Ejercicio40Tipos {
	
	public static void main(String[] args) {
		
		// tipos basicos
		
		byte byEdad = 30;
		double dAltura = 1.75; // ocupa 64
		char cInicial = 'A';
		boolean bEstudiante = true;
		int iNum = 3; //ocupa 32
		
		System.out.println("Edad: "+byEdad );
		System.out.println("Altura: "+dAltura );
		System.out.println("Inicial: "+cInicial );
		System.out.println("Estudiante: "+bEstudiante );
		System.out.println("Número: "+iNum );

		double dNum = iNum;
		System.out.println("dNum: "+dNum );
		
		//si Dnum vale 3.0 cuanto vale iNum2?
		//int iNum2 = dNum;
		//System.out.println("iNum2:"+iNum2 );
		
		//lo que si puedo hacer es cortarlo (quedarme con la parte entera)
		int iNum2 = (int) dNum;
		System.out.println("iNum2: "+iNum2);
		
		
		
	}

}
