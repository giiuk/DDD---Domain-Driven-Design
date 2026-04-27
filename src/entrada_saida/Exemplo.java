//Entrar com dois valores, realizar a soma deles e exibir o resultado

package entrada_saida; //pacote

import java.util.Scanner; //import do Scanner

public class Exemplo {
    public static void main(String [] args) {
        Scanner ler = new Scanner (System.in); // permite que o que o usuário digitar seja capturado

        int a, b, soma; // variáveis que irão participar do programa. No caso o int declara que são todas inteiras

        System.out.printf("Informe o primeiro valor: "); // solicita o valor
        a = ler.nextInt(); // armazena na variável

        System.out.printf("Informe o segundo valor: "); // solicita o valor
        b = ler.nextInt(); // armazena na variável

        soma = a + b; //soma as variáveis em uma outra variável

        //System.out.printf("%d + %d = %d\n", a,b, soma);  // apresenta o resultado na tela
        //System.out.println("A soma dos números " + a + " e " + b + " é igual a: " + soma);

        ler.close(); // fecha o objeto Scanner que foi criado
    }
}
