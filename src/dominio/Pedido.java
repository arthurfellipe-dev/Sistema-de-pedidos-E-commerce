package dominio;

public class Pedido {
    private String codigo;
    private double valorTotal;
    private double pesoKg;
    private StatusPedido status;
    private Entrega entrega;

    public Pedido(String codigo, double valorTotal, double pesoKg, Entrega entrega) {
        this.codigo = codigo;
        this.valorTotal = valorTotal;
        this.pesoKg = pesoKg;
        this.entrega = entrega;
        this.status = StatusPedido.AGUARDANDO_PAGAMENTO;
    }

    public void avancarStatus() {
        switch (status) {
            case AGUARDANDO_PAGAMENTO:
                status = StatusPedido.PAGO;
                break;
            case PAGO:
                status = StatusPedido.EM_SEPARACAO;
                break;
            case EM_SEPARACAO:
                status = StatusPedido.ENVIADO;
                break;
            case ENVIADO:
                status = StatusPedido.ENTREGUE;
                break;
            default:
                System.out.println("Pedido já está em estado final.");
        }

        System.out.println("Status: "  + status.getDescricao());
    }

    public void cancelar() {
        if (status.podeCancelar()) {
            status = StatusPedido.CANCELADO;
            System.out.println("Pedido " + codigo + " cancelado.");
        } else {
            System.out.println("Não é possível cancelar: pedido já foi " + status.getDescricao());
        }
    }

    public double getValorFinal() {
        return valorTotal + entrega.calcularCusto(pesoKg);
    }

    public void exibirResumo() {
        System.out.println("\nPedido:    " + codigo);
        System.out.println("Status:    " + status.getDescricao());
        System.out.println("Valor:     R$ " + String.format("%.2f", valorTotal));
        entrega.exibirResumo(pesoKg);
    }
}