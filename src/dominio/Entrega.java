package dominio;

public abstract class Entrega {
    private String enderecoDestino;

    public Entrega(String enderecoDestino) {
        this.enderecoDestino = enderecoDestino;
    }

    public abstract int calcularPrazoEmDias();
    public abstract double calcularCusto(double pesoKg);

    public void exibirResumo(double pesoKg) {
        System.out.println("Endereço:  " + enderecoDestino);
        System.out.println("Prazo:     " + calcularPrazoEmDias() + " dias úteis");
        System.out.println("Frete:     R$ " + String.format("%.2f", calcularCusto(pesoKg)) + "\n");
    }

    public String getEnderecoDestino() {
        return enderecoDestino;
    }
}
