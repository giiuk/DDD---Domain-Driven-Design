//Entrar via teclado com o valor de cinco produtos. Após as entradas, digitar um valor referente ao pagamento da somatória destes valores. Calcular e exibir o troco que deverá ser devolvido.


package entrada_saida;

import java.util.Scanner;

public class Exercicio7 {
    static void main() {
        Scanner ler = new Scanner(System.in);

        double prod1, prod2, prod3, prod4, prod5, soma,pagamento, troco;

        System.out.printf("Digite o valor do primeiro produto: ");
        prod1 = ler.nextDouble();

        System.out.printf("Digite o valor do segundo produto: ");
        prod2 = ler.nextDouble();

        System.out.printf("Digite o valor do terceiro produto: ");
        prod3 = ler.nextDouble();

        System.out.printf("Digite o valor do quarto produto: ");
        prod4 = ler.nextDouble();

        System.out.printf("Digite o valor do quinto produto: ");
        prod5 = ler.nextDouble();

        soma = prod1 + prod2 + prod3 + prod4 + prod5;

        System.out.printf("Digite o valor do pagamento: ");
        pagamento = ler.nextDouble();

        troco = pagamento - soma;

        System.out.printf("O total dos produtos foi R$ %.2f e o pagamento foi R$ %.2f. Sendo assim o troco é R$ %.2f.", soma, pagamento, troco);

    }
}
