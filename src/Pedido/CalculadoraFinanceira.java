package Pedido;

public class CalculadoraFinanceira {
    public double calcularTotalComTaxas(Pedido pedido) {
        double frete = (pedido.getValorTotal() < 500.00) ? 50.00 : 0.0;
        double impostos = pedido.getValorTotal() * 0.15;
        return pedido.getValorTotal() + frete + impostos;
    }
}