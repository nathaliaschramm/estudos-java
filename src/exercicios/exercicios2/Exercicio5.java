package exercicios.exercicios2;
//Com base na tabela abaixo, escreva um programa que leia o código de um item e a quantidade 
// deste item. A seguir, calcule e mostre o valor da conta a pagar.

import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Informe o código e a quantidade do item: ");
        int codigo = sc.nextInt();
        int quantidade = sc.nextInt();

        if (codigo == 1){
            double total = 4 * quantidade;
            System.out.printf("Total: R$%.2f%n", total);
        } else if (codigo == 2) {
            double total = 4.50 * quantidade;
            System.out.printf("Total: R$%.2f%n", total);
        } else if (codigo == 3) {
            double total = 5 * quantidade;
            System.out.printf("Total: R$%.2f%n", total);
        } else if (codigo == 4) {
            double total = 2 * quantidade;
            System.out.printf("Total: R$%.2f%n", total);
        } else {
            double total = 1.50 * quantidade;
            System.out.printf("Total: R$%.2f%n", total);
        }
        sc.close();
    }
}
