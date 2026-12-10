package exercicios.exercicios1;

import java.util.Scanner;

//Faça um programa para ler dois valores inteiros, e depois mostrar na tela a soma desses números com uma
//mensagem explicativa, conforme exemplos.
public class Exercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um valor para A: ");
        int a = sc.nextInt();

        System.out.println("Digite um valor para B: ");
        int b = sc.nextInt();

        int soma = a + b;
        System.out.println("Soma de a + b = " + soma);
        //prof colocou aqui no final
        sc.close();
    }
}
