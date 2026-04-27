package classe_atributo;

import java.util.Scanner;

public class ProgramaCliente {
    public static void main(String[] args) {
        Scanner ler = new Scanner (System.in);

        Cliente[] listaCliente = new Cliente[10];

        for (int i =0; i<5; i++){
            Cliente c = new Cliente();

            System.out.printf("Digite o id do %d cliente: ", i+1);
            c.id = ler.nextInt();

            System.out.printf("Digite o nome do %d cliente: ", i+1);
            c.nome = ler.next();

            System.out.printf("Digite a idade do %d cliente: ", i+1);
            c.idade = ler.nextInt();

            System.out.printf("Digite o email do %d cliente: ", i+1);
            c.email = ler.next();

            listaCliente[i] = c;

        }

        for (int i = 0;i<5;i++){
            if (listaCliente[i].idade > 18){
                System.out.println(listaCliente[i].nome);
            }
        }
        ler.close();
    }

}
