package padroescomportamentais.command;

public class TransferirComando implements Comando {

    private ContaBancaria origem;
    private ContaBancaria destino;
    private double valor;

    public TransferirComando(ContaBancaria origem, ContaBancaria destino, double valor) {
        this.origem = origem;
        this.destino = destino;
        this.valor = valor;
    }

    @Override
    public void executar() {
        origem.sacar(valor);
        destino.depositar(valor);
    }

    @Override
    public void desfazer() {
        destino.sacar(valor);
        origem.depositar(valor);
    }
}
