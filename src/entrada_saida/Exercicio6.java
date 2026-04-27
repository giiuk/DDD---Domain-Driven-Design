//Entrar via teclado com o valor da cotação do dólar e uma certa quantidade de dólares. Calcular e exibir o valor correspondente em Reais (R$).

package entrada_saida;

import java.util.Scanner;

public class Exercicio6 {
    static void main() {
        Scanner ler = new Scanner(System.in);

        double cotacao, dolar,real;

        System.out.printf("Digite o valor da cotação do dolar: ");
        cotacao = ler.nextDouble();

        System.out.printf("Digite a quantidade de dolar: ");
        dolar = ler.nextDouble();

        real = cotacao * dolar;

        System.out.println("O valor: " +dolar+ " em reais fica: R$" +real);

        ler.close();

    }
}
