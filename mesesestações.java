package aula3;

import java.util.Scanner;

public class mesesestações{

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String nome;
        int mes;
        String nomeMes = "";
        String estacao = "";

       
        System.out.print("Digite seu nome: ");
        nome = scanner.nextLine();

      
        System.out.print("Digite o número do mês (1 a 12): ");
        mes = scanner.nextInt();

      
        switch (mes) {
            case 1:
                nomeMes = "Janeiro";
                estacao = "Verão";
                break;
            case 2:
                nomeMes = "Fevereiro";
                estacao = "Verão";
                break;
            case 3:
                nomeMes = "Março";
                estacao = "Outono";
                break;
            case 4:
                nomeMes = "Abril";
                estacao = "Outono";
                break;
            case 5:
                nomeMes = "Maio";
                estacao = "Outono";
                break;
            case 6:
                nomeMes = "Junho";
                estacao = "Inverno";
                break;
            case 7:
                nomeMes = "Julho";
                estacao = "Inverno";
                break;
            case 8:
                nomeMes = "Agosto";
                estacao = "Inverno";
                break;
            case 9:
                nomeMes = "Setembro";
                estacao = "Primavera";
                break;
            case 10:
                nomeMes = "Outubro";
                estacao = "Primavera";
                break;
            case 11:
                nomeMes = "Novembro";
                estacao = "Primavera";
                break;
            case 12:
                nomeMes = "Dezembro";
                estacao = "Verão";
                break;
            default:
                System.out.println("Mês inválido!");
                scanner.close();
                return;
        }

       
        System.out.println("\nOlá, " + nome + "!");
        System.out.println("O mês de " + nomeMes + " pertence à estação: " + estacao + ".");

        scanner.close();
    }
}