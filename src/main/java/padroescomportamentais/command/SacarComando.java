package padroescomportamentais.command;

public class SacarComando implements Comando {

    private ContaBancaria conta;
    private double valor;

    public SacarComando(ContaBancaria conta, double valor) {
        this.conta = conta;
        this.valor = valor;
    }

    @Override
    public void executar() {
        conta.sacar(valor);
    }

    @Override
    public void desfazer() {
        conta.depositar(valor);
    }
}
