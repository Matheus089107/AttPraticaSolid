package Pedido;

public class ValidandoEstoque {
    public void verificarDisponibilidade(Pedido pedido) throws Exception {
        if (pedido.getQuantidadeItens() > 100) {
            throw new Exception("Estoque insuficiente para a quantidade solicitada.");
        }
    }
}