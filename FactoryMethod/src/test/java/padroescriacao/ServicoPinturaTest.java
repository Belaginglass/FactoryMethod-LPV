package padroescriacao;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServicoPinturaTest {
    @Test
    void deveExecutarPintura() {
        IServico servico = ServicoFactory.obterServico("Pintura");
        assertEquals("Pintura da lataria efetuada", servico.executar());
    }

    @Test
    void deveCancelarPintura() {
        IServico servico = ServicoFactory.obterServico("Pintura");
        assertEquals("Pintura da lataria cancelada", servico.cancelar());
    }

}