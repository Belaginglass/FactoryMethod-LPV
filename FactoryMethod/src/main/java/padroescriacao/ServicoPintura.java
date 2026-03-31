package padroescriacao;

public class ServicoPintura implements IServico{

    public String executar() {
        return "Pintura da lataria efetuada";
    }


    public String cancelar() {
        return "Pintura da lataria cancelada";
    }
}
