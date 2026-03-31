package padroescriacao;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServicoBalanceamentoTest {

    @Test
    void deveExecutarBalanceamento() {
        IServico servico = ServicoFactory.obterServico("Balanceamento");
        assertEquals("Balanceamento efetuado", servico.executar());
    }

    @Test
    void deveCancelarBalanceamento() {
        IServico servico = ServicoFactory.obterServico("Balanceamento");
        assertEquals("Balanceamento cancelado", servico.cancelar());
    }
}