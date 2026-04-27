//Entrar via teclado com um valor (X) qualquer. Travar a digitação, no sentido de aceitar somente valores positivos. Solicitar o intervalo que o programa que deverá calcular a tabuada do valor digitado, sendo que o segundo valor (B), deverá ser maior que o primeiro (A), caso contrário, digitar novamente somente o segundo. Após a validação dos dados, exibir a tabuada do valor digitado, no intervalo decrescente, ou seja, a tabuada de X no intervalo de B para A.

//usando While
package estruturas_repeticao;

import java.util.Scanner;

public class Exercicio4 {
    static void main() {
        Scanner ler = new Scanner (System.in);

        int x,a,b,i,t;

        System.out.print("Digite um número para obter a tabuada: ");
        x = ler.nextInt();

        while(x <= 0){
            System.out.print("Inválido! Digite um valor positivo:  ");
            x = ler.nextInt();
        }

        System.out.printf("Digite o intervalo inicial da tabuada: ");
        a = ler.nextInt();

        System.out.printf("Digite o intervalo final da tabuada: ");
        b = ler.nextInt();

        while(b <= a){
            System.out.printf("Inválido! O intervalo final precisa ser maior!\nDigite novamente: ");
            b = ler.nextInt();
        }

        i = b;
        while(i >= a){
            t = x * i;
            System.out.printf("\n%d X %d = %d" ,x,i,t);
            i--;
        }

        ler.close();

    }
}
