//. Entrar via teclado com um valor qualquer. Travar a digitação, no sentido de aceitar somente valores positivos. Após a digitação, exibir a tabuada do valor solicitado, no intervalo de um a dez.

package estruturas_repeticao;

import java.util.Scanner;

//Usando for
public class Exercicio3 {
    static void main() {
        Scanner ler = new Scanner(System.in);

        int num, t;

        System.out.print("Digite um valor: ");
        num = ler.nextInt();

        while( num <= 0){
            System.out.printf("Inválido! Digite um número positivo: ");
            num = ler.nextInt();
        }
        for (int i = 1; i<=10; i++){
            t = num * i;
            System.out.printf("\n%d x %d = %d", num, i, t);
        }
        ler.close();
    }
}
