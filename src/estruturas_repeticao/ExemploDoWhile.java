///Fazer um programa para receber um número e validar se esse número é positivo. Após isso, exibir a tabuada de 1 a 10 desse número:

package estruturas_repeticao;

import java.util.Scanner;

public class ExemploDoWhile {
    static void main() {
        Scanner ler = new Scanner (System.in);

        int num,t, i;

        do{
            System.out.printf("Digite um número positivo: ");
            num = ler.nextInt();
        }
        while (num <= 0 );

        i = 1;

        do{
            t = num * i;
            System.out.printf("\n%d X %d = %d", num, i, t);
            i++;
        }
        while(i <= 10);
    }
}
