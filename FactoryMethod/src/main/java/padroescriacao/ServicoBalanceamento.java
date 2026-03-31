package padroescriacao;

public class ServicoBalanceamento implements IServico{
    public String executar() {
        return "Balanceamento efetuado";
    }

    public String cancelar() {
        return "Balanceamento cancelado";
    }
}
