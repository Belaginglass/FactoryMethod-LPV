package padroescriacao;

public class ServicoBorracharia implements IServico{

    public String executar() {

        return "Reparo em pneu efetuado";
    }


    public String cancelar() {
        return "Reparo em pneu cancelado";
    }
}
