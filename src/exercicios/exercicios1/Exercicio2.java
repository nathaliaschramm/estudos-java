package exercicios.exercicios1;

import java.util.Scanner;

//Faça um programa para ler o valor do raio de um círculo, e depois mostrar o valor da área deste 
//círculo com quatro casas decimais conforme exemplos.
//Fórmula da área: area = π . raio2
//Considere o valor de π = 3.14159
public class Exercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe o valor do raio do círculo: ");
        double raio = sc.nextDouble();
        sc.close();

        double area = 3.14159 * (Math.pow(raio, 2.0));

        System.out.printf("Área: %.4f%n", area);
    }
}
