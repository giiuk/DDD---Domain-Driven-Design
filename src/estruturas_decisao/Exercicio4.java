//Entrar com o peso e a altura de uma determinada pessoa. Após a digitação, exibir se esta pessoa está ou não com seu peso ideal. Fórmula: peso/altura².

package estruturas_decisao;

import java.util.Scanner;

public class Exercicio4 {
    static void main() {
        Scanner ler = new Scanner(System.in);

        double altura, peso, imc;

        System.out.printf("Digite sua altura em cm: ");
        altura = ler.nextDouble();

        System.out.printf("Digite seu peso em kg: ");
        peso = ler.nextDouble();

        imc = peso / (Math.pow(altura, 2));

        System.out.printf("O seu IMC é: %.1f\n", imc);

        if(imc < 20){
            System.out.println("Você está abaixo do peso!");
        } else if (imc < 25) {
            System.out.println("Você está no peso ideal!");

        }else{
            System.out.println("Você está acima do peso!");
        }


    }
}
