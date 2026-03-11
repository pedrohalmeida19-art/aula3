package aula3;

import java.util.Scanner;

public class combustivel {
	public static void main(String[] args) {
		
		int porcentagem;
		
		Scanner ler = new Scanner(System.in);
		
		System.out.println("informe a porcentagem");
		
		porcentagem = ler.nextInt();
				ler.close();
		
				if (porcentagem >20) {
					System.out.println("o foguete pode explodir");
				} else if (porcentagem <60) {
					System.out.println(" o foguete ficará muito pesado");
				} else if (porcentagem <50) {
					System.out.println("aceitavel");
				} else if (porcentagem >30 ) {
					System.out.println("todos ou outros são aceitaveis");
					
					
					
				}
		
	}

}
