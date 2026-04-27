//Entrar via teclado, com dois valores distintos. Exibir o maior deles.

package estruturas_decisao;

import java.util.Scanner;

public class Exercicio1 {
    static void main() {
        Scanner ler = new Scanner(System.in);

        int a, b;

        System.out.printf("Digite o primeiro valor: ");
        a = ler.nextInt();

        System.out.printf("Digite o segundo valor: ");
        b = ler.nextInt();

        if (a > b){
            System.out.println(+a+ " é maior que " +b);
        } else if (a < b) {
            System.out.println(+b+ " é maior que " +a);

        }else{
            System.out.println("Os valores são iguais");
        }

        ler.close();
    }
}
