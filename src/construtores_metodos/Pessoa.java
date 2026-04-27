package construtores_metodos;

public class Pessoa {
    public int id;
    public String nome;
    public double saldo;

    Pessoa(){

    }

    Pessoa(int id,String nome,double saldo){
        this.id = id;
        this.nome = nome;
        this.saldo = saldo;

    }

    public String exibirNome(){
        return (this.id + " - " + this.nome);
    }

    public void depositar(double valorDeposito) {
        this.saldo = this.saldo + valorDeposito;
    }

    public String exibirNomeSaldo(int opcao){
        String texto;

        if(opcao == 1)
            texto = this.nome + " - R$ " + this.saldo;
        else
            texto = this.nome + " - U$ " + (this.saldo/4.70);

        return texto;
    }
}

