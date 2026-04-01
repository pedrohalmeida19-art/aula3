package aula3;
 
  import java.util.Scanner;

public class pressãofoguete {
	
	public static void main(String[] args) {
		int pressao;
		
  Scanner ler = new Scanner(System.in);
  
			System.out.println("informe a pressão");
			  pressao = ler.nextInt();
		ler.close();
		
		
		


		
		
		if (pressao <60) {
			  System.out.println("Fraca");
		
		} else if (pressao >90) {
			  System.out.println("ideal");
		  } else if (pressao >110) {
			  System.out.println("alta");
		  } else if (pressao >150) {
			  System.out.println("vai explodir!!");
		  }
	}

}
