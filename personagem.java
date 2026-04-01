package aula3;
 
import java.util.Scanner;


public class personagem {
	
	
  public static void main(String[] args) {
		    Scanner scanner = new Scanner(System.in);

		       System.out.print("Digite o nome do personagem: ");
		        String nome = scanner.nextLine();

		        System.out.print("Digite a força do personagem (1 a 100): ");
		        int forca = scanner.nextInt();

		        if (forca < 1 || forca > 100) {
		            System.out.println("Erro: valor de força inválido!");
		    } else if (forca <= 20) {
		            System.out.println(nome + " é classificado como Iniciante ");
		    } else if (forca <= 50) {
		            System.out.println(nome + " é classificado como Guerreiro ");
		    } else if (forca <= 80) {
		            System.out.println(nome + " é classificado como Elite ");
		    } else {
		            System.out.println(nome + " é classificado como Lendário ");
		        }

		        scanner.close();
		    }
		}