package classe_atributo;

import java.util.Scanner;

public class ProgramaProduto {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        Produto[] listaProduto = new Produto[10];

        for (int i = 0; i <  10 ; i++){
            Produto p = new Produto();

            System.out.printf("Digite o ID do %d produto: ", i+1);
            p.id = ler.nextInt();

            System.out.printf("Digite a descrição do %d produto: ", i+1);
            p.descricao = ler.next();

            System.out.printf("Digite o valor do %d produto: ", i+1);
            p.valor = ler.nextDouble();

            System.out.printf("Digite a quantidade do %d produto: ", i+1);
            p.quantidade = ler.nextDouble();

            listaProduto[i] = p;
        }
        for (int i = 0; i < 10;i++){
            if (listaProduto[i].valor < 100 && listaProduto[i].quantidade > 10){
                System.out.printf(listaProduto[i].descricao);
            }
        }
        ler.close();
    }
}
