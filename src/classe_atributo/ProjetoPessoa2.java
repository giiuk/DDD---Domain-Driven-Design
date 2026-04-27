package classe_atributo;

import java.util.Scanner;

public class ProjetoPessoa2 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        Pessoa2[] listaPessoa = new Pessoa2[10];

        for (int i = 0; i <= 2;i++){
            Pessoa2 a = new Pessoa2();

            System.out.printf("Digite o nome da %d pessoa: ", i +1);
            a.nome = ler.next();

            System.out.printf("Digite a idade da %d pessoa:  ", i +1);
            a.idade = ler.nextInt();

            System.out.printf("Digite o email da %d pessoa: ", i + 1);
            a.email = ler.next();

            listaPessoa[i] = a;
        }

        for(int i = 0; i<= 2; i ++){
            System.out.printf(listaPessoa[i].nome);
        }
        ler.close();
    }
}
