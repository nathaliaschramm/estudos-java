package estudos;

import java.util.Scanner;

public class ScannerEstudo {
    public static void main(String[] args) {
        //chamando a classe e criando um objeto
        //sc é um objetivo do tipo Scanner
        //o System.in é um modo de associar o objeto sc ao teclado no modo console
        Scanner sc = new Scanner(System.in);
        
        //o nextLine lê várias palavras de uma vez
        System.out.println("Digite seu nome: ");
        String nome = sc.nextLine();

        System.out.println("Digite sua idade: ");
        int idade = sc.nextInt();

        System.out.println("Digite seu salário: ");
        double salario = sc.nextDouble();
        //tem que fechar o sc pq ele sempre fica esperando alguma info
        sc.close();

        System.out.println("Seu nome é: " + nome);
        System.out.println("Sua idade é: " + idade + " anos");
        System.out.printf("Seu salário é: R$ %.2f%n", salario);
    }
}
