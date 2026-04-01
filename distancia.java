package aula3;

import java.util.Scanner;

public class distancia {

	public static void main(String[] args) {
		int  distancia;
		
		Scanner ler = new  Scanner (System.in);
		
		System.out.println("infrome a distancia");
		distancia = ler.nextInt();
		
		ler.close();
		
		if  (distancia >150) {
			System.out.println("poucos graus");
		} else if (distancia >90) {
			System.out.println("medio graus");
		}else if (distancia >30) {
				System.out.println("muito grau");
			}
				
			
			
		} 
		
	}

