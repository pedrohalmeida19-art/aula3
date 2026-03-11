package aula3;

import java.util.Scanner;

public class metros {
	
	public static void main(String[] args) {
		int metragem;
		
		Scanner ler = new Scanner(System.in);
		
	System.out.println("informe a metragem");
	metragem = ler.nextInt();
	
	ler.close();
	  
	   if (metragem >=150) {
		   System.out.println("medalha de ouro");
	   } else if (metragem >=149) {
		   System.out.println("medalha de prata");
	   } else if (metragem >=99) {
		   System.out.println("medalha de bronze");
	   } else if (metragem >=50) {
		   System.out.println("sem medalha");
	 
		   
	   
		   
	
	   }
	
	
	
		
	}
	

}
