package construtores_metodos;

public class ClientesBanco {
    public String agencia;
    public String conta;
    public double saldo;
    public String nome;

    ClientesBanco(){

    }

    ClientesBanco(String agencia, String conta,double saldo,String nome){
        this.agencia = agencia;
        this.conta = conta;
        this.saldo = saldo;
        this.nome = nome;
    }

    public void depositar(double valorDeposito){
        this.saldo = this.saldo + valorDeposito;
    }

    public void sacar(double valorSaque){
        this.saldo = valorSaque;
    }

    public double emitirSaldo(){
        return this.saldo;
    }



}
