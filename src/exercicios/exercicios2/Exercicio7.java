package exercicios.exercicios2;

import java.util.Scanner;

public class Exercicio7 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Informe dois valores: ");
        float valorX = sc.nextFloat();
        float valorY = sc.nextFloat();

        if (valorX > 0 && valorY > 0) {
            System.out.println("Q1");
        } else if (valorX > 0 && valorY < 0) {
            System.out.println("Q4");
        } else if (valorX < 0 && valorY > 0) {
            System.out.println("Q2");
        } else if (valorX < 0 && valorY < 0) {
            System.out.println("Q3");
        } else if (valorX == 0) {
            if (valorY > 0 || valorY < 0) {
                System.out.println("Eixo Y");
            } else if (valorY == 0) {
                System.out.println("Origem");
            }
        } else if (valorY == 0 ) {
            if (valorX > 0 || valorX < 0) {
                System.out.println("Eixo X");
            } else if (valorX == 0) {
                System.out.println("Origem");
            }
        }
        sc.close();
    }
}
