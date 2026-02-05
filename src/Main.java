import Pedido.*;

public class Main {
    public static void main(String[] args) {
        ServicoPedido servico = new ServicoPedido();

        System.out.println("=== CENÁRIO 1: PEDIDO DENTRO DAS REGRAS ===");
        Pedido pedidoValido = new Pedido(
                "PED-001",
                600.00,
                10,
                "cliente.feliz@email.com"
        );
        servico.processar(pedidoValido);

        System.out.println("\n" + "=".repeat(40) + "\n");

        System.out.println(": FALHA NA VALIDAÇÃO DE ESTOQUE");
        Pedido pedidoGrande = new Pedido(
                "PED-002",
                1500.00,
                250,
                "cliente.atacadista@email.com"
        );
        servico.processar(pedidoGrande);
    }
}