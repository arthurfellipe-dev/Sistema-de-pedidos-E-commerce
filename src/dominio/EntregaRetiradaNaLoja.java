package dominio;

public class EntregaRetiradaNaLoja extends  Entrega {

    public EntregaRetiradaNaLoja() {
        super("Retirada Na Loja");
    }

    @Override
    public int calcularPrazoEmDias() {
        return 0;
    }

    @Override
    public double calcularCusto(double pesoKg) {
        return 0;
    }
}
