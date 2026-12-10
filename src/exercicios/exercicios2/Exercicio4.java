package exercicios.exercicios2;

import java.util.Scanner;

//Leia a hora inicial e a hora final de um jogo. A seguir calcule a duração do jogo, sabendo que 
// o mesmo pode começar em um dia e terminar em outro, tendo uma duração mínima de 1 hora e 
// máxima de 24 horas.
public class Exercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe a hora inicial: ");
        int horaInicial = sc.nextInt();

        System.out.println("Informe a hora final: ");
        int horaFinal = sc.nextInt();

        

        sc.close();
    }
}
