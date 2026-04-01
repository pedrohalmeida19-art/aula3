package aula3;

import java.util.Scanner;

public class geração {
	 
	public static void main(String[] args) {
	
	Scanner ler = new Scanner(System.in);

	System.out.print("Digite o ano de nascimento: ");
	int ano = ler.nextInt();

	if (ano >= 1946 && ano <= 1964) {
	System.out.println("Baby Boomers");
	} else if (ano >= 1965 && ano <= 1980) {
	System.out.println("Geração X");
	} else if (ano >= 1981 && ano <= 1996) {
	System.out.println("Millennials (Geração Y)");
	} else if (ano >= 1997 && ano <= 2010) {
	System.out.println("Geração Z");
	} else if (ano > 2010) {
	System.out.println("Geração Alpha");
	} else {
	System.out.println("Ano fora das gerações informadas");
	}

	}
	
}

