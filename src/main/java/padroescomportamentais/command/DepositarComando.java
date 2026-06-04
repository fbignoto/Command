package padroescomportamentais.command;

public class DepositarComando implements Comando {

    private ContaBancaria conta;
    private double valor;

    public DepositarComando(ContaBancaria conta, double valor) {
        this.conta = conta;
        this.valor = valor;
    }

    @Override
    public void executar() {
        conta.depositar(valor);
    }

    @Override
    public void desfazer() {
        conta.sacar(valor);
    }
}
