package estudos;

public class ManipulacaoString {
    public static void main(String[] args) {
        String x = "Olá mundo, esse é o novo mundo";
        //quantidade de caracteres
        System.out.println(x.length());
        //concatenação
        System.out.println(x + " concatenada");
        //verificar se uma frase contém um tipo de caracter ou palavra, retorna true ou false
        System.out.println(x.contains("novo"));
        System.out.println(x.contains("abuble"));
        //descobrir o índice de um caracter ou do início de uma palavra numa frase
        System.out.println(x.indexOf("mundo"));
        //decobrir o índice da últime vez que ocorreu o caracter ou início da palavra numa frase
        System.out.println(x.lastIndexOf("mundo"));
        //jogando tudo pra maiúscula
        System.out.println(x.toUpperCase());
        //remover espaços desnecessários
        System.out.println(x.trim());
        //retorna a frase a partir do índice escolhido
        System.out.println(x.substring(8));
    }
}
