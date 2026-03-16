package dominio;

public class EntregaExpresso extends Entrega {

    public EntregaExpresso(String enderecoDestino) {
        super(enderecoDestino);
    }

    @Override
    public int calcularPrazoEmDias() {
        return 2;
    }

    @Override
    public double calcularCusto(double pesoKg) {
        return 15.00 + (pesoKg * 4.50);
    }
}