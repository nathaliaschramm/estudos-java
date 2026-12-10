package exercicios.exercicios2;

import java.util.Scanner;

//Leia 2 valores inteiros (A e B). Após, o programa deve mostrar uma mensagem "Sao Multiplos" ou 
// "Nao sao Multiplos", indicando se os valores lidos são múltiplos entre si. 
// Atenção: os números devem poder ser digitados em ordem crescente ou decrescente.
public class Exercicio3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Informe um valor para A: ");
        int a = sc.nextInt();

        System.out.println("Informe um valor para B: ");
        int b = sc.nextInt();
        
        if (a > b) {
            if (a % b == 0) {
                System.out.println("São múltiplos");
            }
            else {
            System.out.println("Não são múltiplos.");
            }
        } else if (b % a == 0) {
            System.out.println("São múltiplos.");
        }
        else {
            System.out.println("Não são múltiplos.");
        }

        sc.close();
    }
}
