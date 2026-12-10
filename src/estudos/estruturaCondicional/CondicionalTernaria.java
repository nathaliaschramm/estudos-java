package estudos.estruturaCondicional;

import java.util.Scanner;

public class CondicionalTernaria {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Informe o preço do produto: ");
        double preco = sc.nextDouble();

        //se o preço for menor que vinte = preço * 0.1
        //se o preço for maior que vinte = preço * 0.05
        double desconto = (preco < 20.0) ? preco * 0.1 : preco * 0.05;
        
        System.out.printf("O desconto será de R$ %.2f%n", desconto);
        sc.close();
    }
}
