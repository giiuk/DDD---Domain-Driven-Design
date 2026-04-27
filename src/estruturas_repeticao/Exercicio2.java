//Entrar com dois valores via teclado, onde o segundo deverá ser maior que o primeiro. Caso contrário solicitar novamente apenas o segundo valor.

package estruturas_repeticao;

import java.util.Scanner;

public class Exercicio2 {
    static void main() {
        Scanner ler = new Scanner(System.in);

        int a,b;
        System.out.printf("Digite o primeiro número: ");
        a = ler.nextInt();

        System.out.printf("Digite o segundo número: ");
        b = ler.nextInt();

        while ( b <= a){
            System.out.printf("Inválido! O segundo número digitado precisa ser maior que o primeiro! ");
            System.out.printf("Digite novamente: ");
            b = ler.nextInt();
        }
        System.out.println("Primeiro número: " +a+ "\nSegundo número: " +b);
        System.out.println("Fim do programa!");
        ler.close();
    }
}
