package padroescomportamentais.command;

import java.util.ArrayDeque;
import java.util.Deque;

public class CaixaEletronico {

    private Deque<Comando> historico = new ArrayDeque<>();

    public void executar(Comando comando) {
        comando.executar();
        historico.push(comando);
    }

    public void desfazerUltima() {
        if (!historico.isEmpty()) {
            Comando ultimo = historico.pop();
            ultimo.desfazer();
        }
    }

    public int totalOperacoes() {
        return historico.size();
    }
}
