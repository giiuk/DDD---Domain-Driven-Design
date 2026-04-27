//. Entrar via teclado com um valor qualquer. Travar a digitação, no sentido de aceitar somente valores positivos. Após a digitação, exibir a tabuada do valor solicitado, no intervalo de um a dez.

//Usando while
package estruturas_repeticao;

import java.util.Scanner;

public class Exercicio3_1 {
    static void main() {
        Scanner ler = new Scanner(System.in);

        int num, i,t;

        System.out.printf("Digite um valor: ");
        num = ler.nextInt();

        while (num <= 0){
            System.out.printf("Inválido! Precisa ser um valor positivo!\nDigite novamente:  ");
            num = ler.nextInt();
        }
        i = 1;
        while (i <= 10){
            t = num * i;
            System.out.printf("\n%d X %d = %d" ,num,i,t);
            i++;
        }
        ler.close();
    }
}
