package construtores_metodos;

import java.util.Scanner;

public class ProgramaClientesBanco {
    static void main() {
        Scanner ler = new Scanner(System.in);

        ClientesBanco[] listaCliente = new ClientesBanco[20];
        int opcao, id=0,id_cliente;

        String nome, agencia, conta;

        double valor;

        while (true){
            System.out.println("=== Menu JAVA Banking ===");
            System.out.println("1 - Cadastrar Cliente");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Emitir Saldo");
            System.out.println("5 - Sair");

            System.out.printf("Digite a opção desejada: ");
            opcao = ler.nextInt();

            if(opcao == 1){
                System.out.printf("Digite o nome do cliente: ");
                nome = ler.next();

                System.out.printf("Digite a agência do cliente ");
                agencia = ler.next();

                System.out.printf("Digite a conta do cliente ");
                conta = ler.next();

                ClientesBanco c = new ClientesBanco(agencia,conta,0,nome);

                listaCliente[id] = c;
                id++;

                System.out.println("Cliente cadastrado com sucesso!");

            } else if (opcao == 2) {
                System.out.printf("Lista de clientes: ");
                for (int i = 0; i< id; i++){
                    System.out.println("Id: " + i + " | Agencia: " + listaCliente[i].agencia + " | Conta: " + listaCliente[i].conta + " | Nome: " + listaCliente[i].nome + " | Saldo: " + listaCliente[i].saldo);
                }

            }

            }
        }
    }

