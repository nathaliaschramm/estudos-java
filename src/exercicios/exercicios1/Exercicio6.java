package exercicios.exercicios1;

import java.util.Scanner;

//Fazer um programa que leia três valores com ponto flutuante de dupla precisão: A, B e C. 
// Em seguida, calcule e mostre:
//a) a área do triângulo retângulo que tem A por base e C por altura.
//b) a área do círculo de raio C. (pi = 3.14159)
//c) a área do trapézio que tem A e B por bases e C por altura.
//d) a área do quadrado que tem lado B.
//e) a área do retângulo que tem lados A e B.

public class Exercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe 3 valores: ");
        float a = sc.nextFloat();
        float b = sc.nextFloat();
        float c = sc.nextFloat();
        sc.close();

        //a) a área do triângulo retângulo que tem A por base e C por altura.
        double areaTriangulo = (a * c) / 2;
        System.out.printf("Triângulo: %.3f%n", areaTriangulo);

        //b) a área do círculo de raio C. (pi = 3.14159)
        double areaCirculo = 3.14159 * (Math.pow(c, 2.0));
        System.out.printf("Círculo: %.3f%n", areaCirculo);

        //c) a área do trapézio que tem A e B por bases e C por altura.
        double areaTrapezio = ((a + b) * c) / 2;
        System.out.printf("Trapézio: %.3f%n", areaTrapezio);

        //d) a área do quadrado que tem lado B.
        double areaQuadrado = b * b;
        System.out.printf("Quadrado: %.3f%n", areaQuadrado);

        //e) a área do retângulo que tem lados A e B.
        double areaRetangulo = a * b;
        System.out.printf("Retângulo: %.3f%n", areaRetangulo);
    }
}
