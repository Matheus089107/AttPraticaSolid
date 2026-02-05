package Pedido;

public class ServicoNotificacao {
    public void enviarConfirmacao(Pedido pedido) {
        System.out.println("[EMAIL] Enviando confirmação para: " + pedido.getEmailCliente());
    }
}