package exercicios.exercicios1;

import java.util.Scanner;

//Fazer um programa que leia o número de um funcionário, seu número de horas trabalhadas, 
// o valor que recebe por hora e calcula o salário desse funcionário. A seguir, mostre o número 
// e o salário do funcionário, com duas casas decimais.
public class Exercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe o número do funcionário: ");
        int numeroFuncionario = sc.nextInt();

        System.out.println("Informe o número de horas trabalhadas: ");
        double horasTrabalhadas = sc.nextDouble();

        System.out.println("Salário por hora: ");
        double salarioHora = sc.nextDouble();

        double calculoSalario = horasTrabalhadas * salarioHora;
        System.out.println("Número do funcionário: " + numeroFuncionario);
        System.out.printf("Salário = R$ %.2f%n", calculoSalario);
        sc.close();
    }
}
