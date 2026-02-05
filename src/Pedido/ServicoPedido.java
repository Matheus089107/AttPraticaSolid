package Pedido;

public class ServicoPedido {
    private final ValidandoEstoque validador = new ValidandoEstoque();
    private final CalculadoraFinanceira calculadora = new CalculadoraFinanceira();
    private final PedidoRepository repository = new PedidoRepository();
    private final ServicoNotificacao notificacao = new ServicoNotificacao();

    public void processar(Pedido pedido) {
        try {
            validador.verificarDisponibilidade(pedido);
            double valorFinal = calculadora.calcularTotalComTaxas(pedido);
            pedido.setPago(true);
            repository.salvar(pedido, valorFinal);
            notificacao.enviarConfirmacao(pedido);
            System.out.println("Processamento finalizado com sucesso!");
        } catch (Exception e) {
            System.err.println("Erro no fluxo: " + e.getMessage());
        }
    }
}