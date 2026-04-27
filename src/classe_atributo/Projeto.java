package classe_atributo;


public class Projeto {
   public static void main() {
       //Cria um array contendo 10 posições para armazenar objetos
       Pessoa[] listaPessoas = new Pessoa[10];

       // Instancia (cria) um objeto
       Pessoa a = new Pessoa();

       //Popula o objeto (preenche os atributos do objetos)
       a.id = 1;
       a.nome = "João";

       //Adiciona o objeto na array listaPessoas
       listaPessoas[0] = a;

       //====================================

       Pessoa b = new Pessoa();
       b.id = 2;
       b.nome = "Leticia";

       listaPessoas[1] = b;

       //====================================

       Pessoa c = new Pessoa();
       c.id = 3;
       c.nome = "José";

       listaPessoas[2] = c;

       //====================================

       System.out.printf("Pessoa %d criada com sucesso (%s)!", listaPessoas[0].id,listaPessoas[0].nome);
       System.out.printf("\nPessoa %d criada com sucesso (%s)!", listaPessoas[1].id, listaPessoas[1].nome);
       System.out.printf("\nPessoa %d criada com sucesso (%s)!", listaPessoas[2].id, listaPessoas[2].nome);


   }
}
