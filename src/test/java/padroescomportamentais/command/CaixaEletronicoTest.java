package padroescomportamentais.command;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CaixaEletronicoTest {

    private ContaBancaria contaA;
    private ContaBancaria contaB;
    private CaixaEletronico caixa;

    @BeforeEach
    void preparar() {
        contaA = new ContaBancaria("Alice", 1000.0);
        contaB = new ContaBancaria("Bob", 500.0);
        caixa = new CaixaEletronico();
    }

    @Test
    void deveDepositarNaConta() {
        caixa.executar(new DepositarComando(contaA, 200.0));

        assertEquals(1200.0, contaA.getSaldo(), 0.01);
    }

    @Test
    void deveSacarDaConta() {
        caixa.executar(new SacarComando(contaA, 300.0));

        assertEquals(700.0, contaA.getSaldo(), 0.01);
    }

    @Test
    void deveTransferirEntreContas() {
        caixa.executar(new TransferirComando(contaA, contaB, 400.0));

        assertEquals(600.0, contaA.getSaldo(), 0.01);
        assertEquals(900.0, contaB.getSaldo(), 0.01);
    }

    @Test
    void deveDesfazerDeposito() {
        caixa.executar(new DepositarComando(contaA, 200.0));
        caixa.desfazerUltima();

        assertEquals(1000.0, contaA.getSaldo(), 0.01);
    }

    @Test
    void deveDesfazerSaque() {
        caixa.executar(new SacarComando(contaA, 300.0));
        caixa.desfazerUltima();

        assertEquals(1000.0, contaA.getSaldo(), 0.01);
    }

    @Test
    void deveDesfazerTransferencia() {
        caixa.executar(new TransferirComando(contaA, contaB, 400.0));
        caixa.desfazerUltima();

        assertEquals(1000.0, contaA.getSaldo(), 0.01);
        assertEquals(500.0, contaB.getSaldo(), 0.01);
    }

    @Test
    void deveLancarExcecaoSacarComSaldoInsuficiente() {
        assertThrows(IllegalArgumentException.class, () ->
                caixa.executar(new SacarComando(contaA, 2000.0))
        );
    }

    @Test
    void deveContabilizarOperacoesNoHistorico() {
        caixa.executar(new DepositarComando(contaA, 100.0));
        caixa.executar(new SacarComando(contaA, 50.0));
        caixa.executar(new TransferirComando(contaA, contaB, 200.0));

        assertEquals(3, caixa.totalOperacoes());
    }

    @Test
    void deveDesfazerNaoFazerNadaSemHistorico() {
        caixa.desfazerUltima();
        assertEquals(1000.0, contaA.getSaldo(), 0.01);
    }
}
