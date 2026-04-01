package aula3;

import java.util.Scanner;


public class peso {

	

	
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        System.out.print("Informe seu sexo (M/F): ");
	        String sexo = scanner.nextLine().toUpperCase();

	        System.out.print("Informe seu peso em kg: ");
	        double peso = scanner.nextDouble();

	        if (sexo.equals("M")) {
	            if (peso <= 56.7) {
	                System.out.println("Categoria: Peso Mosca");
	            } else if (peso <= 61.2) {
	                System.out.println("Categoria: Peso Galo");
	            } else if (peso <= 65.8) {
	                System.out.println("Categoria: Peso Pena");
	            } else if (peso <= 70.3) {
	                System.out.println("Categoria: Peso Leve");
	            } else if (peso <= 77.1) {
	                System.out.println("Categoria: Peso Meio-Médio");
	            } else if (peso <= 83.9) {
	                System.out.println("Categoria: Peso Médio");
	            } else if (peso <= 93.0) {
	                System.out.println("Categoria: Peso Meio-Pesado");
	            } else {
	                System.out.println("Categoria: Peso Pesado");
	            }
	        } else if (sexo.equals("F")) {
	            if (peso <= 52.2) {
	                System.out.println("Categoria: Peso Palha");
	            } else {
	                System.out.println("Categoria feminina acima do limite de Peso Palha");
	            }
	        } else {
	            System.out.println("Sexo inválido! Digite M ou F.");
	        }

	        scanner.close();
	    }
	}

