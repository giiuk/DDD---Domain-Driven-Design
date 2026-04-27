//Entrar via teclado, com dois valores distintos. Exibir o menor deles.

package estruturas_decisao;

import java.util.Scanner;

public class Exercicio2 {
    static void main() {
            Scanner ler = new Scanner(System.in);

            int a, b;

            System.out.printf("Digite o primeiro valor: ");
            a = ler.nextInt();

            System.out.printf("Digite o segundo valor: ");
            b = ler.nextInt();

            if (a < b){
                System.out.println(+a+ " é menor que " +b);
            } else if (b < a) {
                System.out.println(+b+ " é menor que " +a);

            }else{
                System.out.println("Os valores são iguais");
            }

            ler.close();
        }
}

