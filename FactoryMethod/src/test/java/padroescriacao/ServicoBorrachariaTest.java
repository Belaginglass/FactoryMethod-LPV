package padroescriacao;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServicoBorrachariaTest {
    @Test
    void deveExecutarBorracharia() {
        IServico servico = ServicoFactory.obterServico("Borracharia");
        assertEquals("Reparo em pneu efetuado", servico.executar());
    }

    @Test
    void deveCancelarBorracharia() {
        IServico servico = ServicoFactory.obterServico("Borracharia");
        assertEquals("Reparo em pneu cancelado", servico.cancelar());
    }

}