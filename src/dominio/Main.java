package dominio;

public class Main {
    public static void main(String[] args) {

        Pedido pedido1 = new Pedido(
                "PED-001", 349.90, 2.5,
                new EntregaExpresso("Rua das Flores, 42 - Salvador-BA")
        );

        Pedido pedido2 = new Pedido(
                "PED-002", 89.90, 0.8,
                new EntregaEconomica("Av. Sete de Setembro, 100 - Salvador-BA")
        );

        Pedido pedido3 = new Pedido(
                "PED-003", 67.00, 1.0,
                new EntregaRetiradaNaLoja()
        );

        pedido1.exibirResumo();
        pedido1.avancarStatus();
        pedido1.avancarStatus();
        pedido1.avancarStatus();
        pedido1.cancelar();
        pedido1.exibirResumo();

        System.out.println();

        pedido2.exibirResumo();
        pedido2.cancelar();
        pedido2.exibirResumo();

        System.out.println();

        pedido3.exibirResumo();
        pedido3.avancarStatus();
        pedido3.cancelar();
        pedido3.exibirResumo();
    }
}
