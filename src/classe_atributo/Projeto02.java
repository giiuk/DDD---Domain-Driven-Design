package classe_atributo;

import java.util.Scanner;

public class Projeto02 {
    static void main() {
        Scanner ler = new Scanner(System.in);

        Pessoa[] listaPessoas = new Pessoa [10];

        for (int i = 0; i <= 2; i++){
            Pessoa p = new Pessoa();

            System.out.printf("Digite o id da pessoa: ");
            p.id = ler.nextInt();

            System.out.printf("Digite o nome da pessoa: ");
            p.nome = ler.next();

            listaPessoas[i] = p;

        }
        for(int i = 0; i <=2; i++){
            System.out.printf("\nPessoa %d criada com sucesso (%s)!", listaPessoas[i].id, listaPessoas[i].nome);
        }
    }
}
