// criar uma rotina de entrada que aceite somente um valor positivo.

package estruturas_repeticao;

import java.util.Scanner;

public class Exercicio1 {
    static void main() {
        Scanner ler = new Scanner(System.in);

        int num;

        System.out.printf("Digite um número: ");
        num = ler.nextInt();

        while(num <= 0){
            System.out.println("Inválido! Apenas número positivo: ");
            System.out.printf("Digite novamente: ");
            num = ler.nextInt();
        }
        System.out.println("FIM!");
        ler.close();
    }
}
