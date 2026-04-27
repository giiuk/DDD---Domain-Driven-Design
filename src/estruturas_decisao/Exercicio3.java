//Calcular e exibir a área de um retângulo, a partir dos valores da base e altura que serão digitados. Se a área for maior que 100, exibir a mensagem “Terreno grande”

package estruturas_decisao;

import java.util.Scanner;

public class Exercicio3 {
    static void main() {
        Scanner ler = new Scanner(System.in);

        double base, altura, area;

        System.out.printf("Digite o valor da base do retângulo: ");
        base = ler.nextDouble();

        System.out.printf("Digite o valor da altura do retângulo: ");
        altura = ler.nextDouble();

        area = base * altura;

        System.out.println("A área do retângulo é de: " +area);

        if(area > 100){
            System.out.println("Terreno grande");
    }else{
            System.out.println("Terreno normal");
        }

        ler.close();
    }


}
