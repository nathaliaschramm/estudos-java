package exercicios.exercicios2;

import java.util.Scanner;

//Fazer um programa para ler um número inteiro e dizer se este número é par ou ímpar.

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe um número: ");
        int numero = sc.nextInt();

        if (numero % 2 == 0) {
            System.out.println("Par.");
        }
        else {
            System.out.println("Ímpar.");
        }
        sc.close();
    }
}
