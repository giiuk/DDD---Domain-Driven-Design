//Entrar com o seu nome e a nota que você tirou na P1. No final exibir a nota.

package entrada_saida;

import java.util.Scanner;

public class Exemplo2 {
    public static void main() {
        Scanner ler = new Scanner(System.in);

        double  nota;
        String nome;

        System.out.printf("Informe o seu nome: ");
        nome = ler.nextLine();

        System.out.printf("Informe a nota que tirou na P1: ");
        nota = ler.nextDouble();

        System.out.println(nome + ", a nota que você tirou na P1 foi: " + nota);

    }
}
