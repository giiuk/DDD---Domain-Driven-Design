//A partir dos valores da base e altura de um triângulo, calcular e exibir sua área.
//Fórmula: area = (b *a) / 2

package entrada_saida;

import java.util.Scanner;

public class Exercicio3 {
    static void main() {
        Scanner ler = new Scanner(System.in);

        double base, altura, area;

        System.out.printf("Digite a base do triângulo: ");
        base = ler.nextDouble();

        System.out.printf("Digite a altura do triângulo: ");
        altura = ler.nextDouble();

        area = (base * altura)/2;

        System.out.printf("A area do triangulo é: %.1f ",area);

        ler.close();
    }
}
