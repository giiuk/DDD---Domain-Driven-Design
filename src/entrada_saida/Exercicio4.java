//Calcular e exibir a média aritmética de quatro valores quaisquer que serão digitados.

package entrada_saida;

import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args){
        Scanner ler = new Scanner (System.in);

        double a, b, c, d, media;

        System.out.printf("Digite a primeira nota: ");
        a = ler.nextDouble();

        System.out.printf("Digite a primeira nota: ");
        b = ler.nextDouble();

        System.out.printf("Digite a primeira nota: ");
        c = ler.nextDouble();

        System.out.printf("Digite a primeira nota: ");
        d = ler.nextDouble();

        media = (a + b + c + d)/4;

        System.out.println("Sua média é: "+ media);

        ler.close();

    }

}
