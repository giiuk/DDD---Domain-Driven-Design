//Calcular e exibir a área de um quadrado, a partir do valor de sua aresta que será digitado
//formula: area = lado * lado

package entrada_saida;

import java.util.Scanner;

public class Exercicio2 {
    static void main() {
        Scanner ler  = new Scanner(System.in);

        int lado, area;

        System.out.printf("Digite o valor do lado do quadrado: ");
        lado = ler.nextInt();

        area = lado * lado;

        System.out.println("A área do quadrado é: " +area);

        ler.close();
    }
}
