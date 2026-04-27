//Exibir a soma dos números inteiros positivos do intervalo de um a cem.

package estruturas_repeticao;

public class Exercicio6 {
    static void main() {

        int soma = 0;
        for (int i = 1; i<=100;i++){
            soma = soma +i;
        }
        System.out.println(soma);

    }
}
