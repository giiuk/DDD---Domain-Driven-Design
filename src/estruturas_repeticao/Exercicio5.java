// Exibir a tabuada dos valores de um a vinte, no intervalo de um a dez. Entre as tabuadas, solicitar que o usuário pressione uma tecla.

package estruturas_repeticao;

import java.util.Scanner;

public class Exercicio5 {
    static void main() {
        Scanner ler = new Scanner(System.in);

        int t;

        for(int num=1; num<=20; num++) {
            for (int i =1; i<=10;i++){
                t = num * i;
                System.out.printf("\n%d X %d = %d", num,i,t);
            }
            System.out.printf("\nPressione uma tecla para continuar...");
            ler.nextLine();
        }
        ler.close();
    }

}
