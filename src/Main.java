//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
Cliente pessoa1 = new Cliente("Lucas Ferreira Maciel", 10);
 Pedido pedido1 = new Pedido("Buchada", 99.90, 2);
 Pedido pedido2 = new Pedido("Cabeça de Bode", 149.90, 1);
 Pedido pedido3 = new Pedido("Sarapatel", 79.90, 1);
ContaRestaurante conta1 = new ContaRestaurante(pessoa1, pedido1, pedido2, pedido3);
// Printagem
 System.out.println("========== CONTA DO RESTAURANTE =========== \n");
 System.out.println("Cliente: " + pessoa1.nomeMaiusculo());
 System.out.println("Primeiro nome: " + pessoa1.getPrimeiroNome());
 System.out.println("Mesa: " + pessoa1.mesa);
 System.out.println("\n Pedidos:");

 Pedido[] pedido = {pedido1, pedido2, pedido3};
 for (int i = 0; i < 3; i ++){
  System.out.printf( "%d - %-15s | Qtd: %2d | Total: %.2f \n", 1+i, pedido[i].descricao, pedido[i].quantidade, pedido[i].calcularTotalItem());
 }
 System.out.printf("\nSubtotal: R$ %.2f \n", conta1.calcularSubtotal());
 System.out.printf("Taxa de Serviço: R$ %.2f\n", conta1.calcularTaxaServico());
 System.out.printf("Desconto: R$ %.2f\n", conta1.calcularDesconto());
 System.out.printf("Valor final: R$ %.2f\n", conta1.calcularValorFinal());
 System.out.println("");
}
