package estudos;

import java.util.Scanner;

public class ComparacaoString {
    public static void main(String[] args) {
        String password = "123456";
        System.out.println("Digite sua senha: ");
        //definição de variável + nome, o system.in é pro usuário digitar

        Scanner scanner = new Scanner(System.in);
        //o nextLine espera receber uma string
        // o next pode recber um int, float, boolean, todos os tipos
        String pass = scanner.nextLine();
        scanner.close();

        //compara a senha com o que o usuário vai digitar
        //retorna true se combinar, e false se não
        System.out.println(password.equals(pass));

    }
}
