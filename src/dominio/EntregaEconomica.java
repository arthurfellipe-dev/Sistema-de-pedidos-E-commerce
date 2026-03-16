package dominio;

public class EntregaEconomica extends Entrega {

    public EntregaEconomica(String enderecoDestino) {
        super(enderecoDestino);
    }

    @Override
    public int calcularPrazoEmDias() {
        return 8;
    }

    @Override
    public double calcularCusto(double pesoKg) {
        return 5.00 + (pesoKg * 1.80);
    }
}