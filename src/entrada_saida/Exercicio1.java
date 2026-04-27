//Entrar via teclado com a base e a altura de um retângulo, calcular e exibir sua área
//formula: area = a * b

package entrada_saida;

import java.util.Scanner;

public class Exercicio1 {
    static void main() {
        Scanner ler = new Scanner(System.in);

        int base,altura,area;

        System.out.printf("Digite a base do retângulo: ");
        base = ler.nextInt();

        System.out.printf("Digite a altura do retângulo: ");
        altura = ler.nextInt();

        area = base * altura;

        System.out.println("O retângulo que possui:\nBase: " +base+ "\nAltura: " +altura+ "\nPossui uma area de: " +area);

        ler.close();
    }
}
