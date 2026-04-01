package aula3;

import java.util.Scanner;
import java.util.Random;

public class jogofutebol {
	
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		Random random = new Random();
		
		System.out.println("informe o lado para chutar");
		System.out.println("1 - esquerda");
		System.out.println("2 - direita");
		System.out.println("3 - meio");
		System.out.println("Digite sua escolha: ");
		 int jogador = Scanner.nextInt();
		
		if (jogador < 1 || jogador > 3) {
            System.out.println("Escolha inválida! Digite 1, 2 ou 3.");
        } else {
            int goleiro = random.nextInt(3) + 1;

            System.out.println("O goleiro escolheu: " + goleiro);

            if (jogador == goleiro) {
                System.out.println("Defesa do goleiro! ");
            } else {
                System.out.println("Gol! ");
            }
        }

       
    }

	}
	


