//Entrar via teclado com o valor de uma temperatura em graus Celsius, calcular e exibir sua temperatura equivalente em Fahrenheit.

package entrada_saida;

import java.util.Scanner;

public class Exercicio5 {
    public static void main(String [] args) {
        Scanner ler = new Scanner(System.in);

        double c, f;

        System.out.printf("Digite a temperatura em Celcius: ");
        c = ler.nextDouble();

        f = (c * 1.8) + 32;

        System.out.printf("A temperatura " +c + "ºC é equivalente a: "  +f+ "ºF") ;

        ler.close();


    }
}
