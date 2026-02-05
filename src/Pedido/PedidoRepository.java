package Pedido;

public class PedidoRepository {
    public void salvar(Pedido pedido, double valorFinal) {
        System.out.println("[DB] Pedido " + pedido.getId() + " persistido com sucesso. Total: R$" + valorFinal);
    }
}