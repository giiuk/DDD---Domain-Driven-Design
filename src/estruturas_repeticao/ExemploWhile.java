//Fazer um programa para receber um número e validar se esse número é positivo. Após isso, exibir a tabuada de 1 a 10 desse número

package estruturas_repeticao;

import java.util.Scanner;

public class ExemploWhile {
    static void main() {
        Scanner ler = new Scanner(System.in);

        int num,t,i;

        System.out.printf("Digite um número positivo: ");
        num = ler.nextInt();

        //enquanto num for menor ou igual a 0
        while(num <= 0){
            System.out.println("Erro, número negativo! Digite um número positivo: ");
            num = ler.nextInt();
        }
        i = 1;

        //enquanto i for menor ou igual a 10
        while (i <= 10){
            t = num * i;
            System.out.printf("\n%d X %d = %d", num,i,t);
            i ++;
        }
    }
}
