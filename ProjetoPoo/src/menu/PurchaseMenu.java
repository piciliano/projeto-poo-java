package menu;

public class PurchaseMenu extends Menu {
    public void show() {
        System.out.println("\nMenu de Compras ---");
        System.out.println("1 - Adicionar item ao carrinho");
        System.out.println("2 - Remover item do carrinho");
        System.out.println("3 - Ver carrinho");
        System.out.println("4 - Finalizar compra");
        System.out.println("5 - Histórico de Compras");
        System.out.println("0 - Voltar");
        System.out.print("Escolha uma opção: ");
    }
}
