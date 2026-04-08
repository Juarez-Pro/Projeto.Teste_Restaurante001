import java.awt.*;

public class ContaRestaurante {
    Cliente cliente;
    Pedido pedido1;
    Pedido pedido2;
    Pedido pedido3;

    ContaRestaurante(Cliente cliente, Pedido pedido1, Pedido pedido2, Pedido pedido3){
        this.cliente = cliente; this.pedido1 = pedido1; this.pedido2 = pedido2; this.pedido3 = pedido3;
    }

    double calcularSubtotal(){
        return pedido1.calcularTotalItem() + pedido2.calcularTotalItem() + pedido3.calcularTotalItem();
    }
    double calcularTaxaServico(){
        if (calcularSubtotal() > 100.0) {
            return this.calcularSubtotal() * 0.1;
        } else {
            return this.calcularSubtotal() * 0.05;
        }
    }
    double calcularDesconto(){

        if (cliente.nomeCompleto.substring(0, 1).equalsIgnoreCase("A")) {
            return 15.0;
        }

        return 0.0;
    }
    double calcularValorFinal(){

        return calcularSubtotal() + calcularTaxaServico() - calcularDesconto();
    }
}
