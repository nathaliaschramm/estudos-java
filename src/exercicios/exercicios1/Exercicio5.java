package exercicios.exercicios1;

import java.util.Scanner;

//Fazer um programa para ler o código de uma peça 1, o número de peças 1, o valor unitário de 
// cada peça 1, o código de uma peça 2, o número de peças 2 e o valor unitário de cada peça 2. 
// Calcule e mostre o valor a ser pago.

public class Exercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Informações da peça 1: ");
        int codigoPecaUm = sc.nextInt();
        int quantidadePecaUm = sc.nextInt();
        double valorUnitarioPecaUm = sc.nextDouble();

        System.out.println("Informações da peça 2: ");
        int codigoPecaDois = sc.nextInt();
        int quantidadePecaDois = sc.nextInt();
        double valorUnitarioPecaDois = sc.nextDouble();

        double totalPecaUm = quantidadePecaUm * valorUnitarioPecaUm;
        double totalPecaDois = quantidadePecaDois * valorUnitarioPecaDois;

        double totalAPagar = totalPecaUm + totalPecaDois;
        System.out.printf("Valor a pagar: R$ %.2f%n", totalAPagar);
        sc.close();
    }
}
