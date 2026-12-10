package exercicios.exercicios2;

import java.util.Scanner;

//Fazer um programa para ler um número inteiro, e depois dizer se este número é negativo ou não
public class Exercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe um número: ");
        int numero = sc.nextInt();

        if (numero < 0) {
            System.out.println("Negativo.");
        }
        else {
            System.out.println("Não negativo.");
        }

        sc.close();
    }
}
