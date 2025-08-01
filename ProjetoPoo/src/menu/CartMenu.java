package menu;

import java.util.List;
import java.util.Scanner;
import model.Client;
import model.ItemPurchase;
import model.Product;
import model.Purchase;
import service.ClientManager;
import service.ProductManager;
import service.PurchaseManager;

public class CartMenu {
    private Scanner scanner = new Scanner(System.in);
    private ClientManager clientManager;
    private ProductManager productManager;
    private PurchaseManager purchaseManager;

    public CartMenu(ClientManager clientManager, ProductManager productManager, PurchaseManager purchaseManager) {
        this.clientManager = clientManager;
        this.productManager = productManager;
        this.purchaseManager = purchaseManager;
    }

    public void show() {
        int option;
        do {
            System.out.println("\n--- MENU DO CARRINHO ---");
            System.out.println("1 - Adicionar produto ao carrinho");
            System.out.println("2 - Remover produto do carrinho");
            System.out.println("3 - Mostrar carrinho");
            System.out.println("4 - Finalizar compra");
            System.out.println("0 - Voltar");
            System.out.print("Escolha uma opção: ");

            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1:
                    addProductToCart();
                    break;
                case 2:
                    removeProductFromCart();
                    break;
                case 3:
                    showCart();
                    break;
                case 4:
                    finalizePurchase();
                    break;
                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;
                default:
                    System.out.println("Opção inválida, tente novamente.");
            }
        } while (option != 0);
    }

    private Client selectClient() {
        List<Client> clients = clientManager.getAllClients();
        if (clients.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return null;
        }
        System.out.println("--- Selecione o cliente ---");
        for (int i = 0; i < clients.size(); i++) {
            System.out.println(i + " - " + clients.get(i).getName());
        }
        System.out.print("Número do cliente: ");
        int index = scanner.nextInt();
        scanner.nextLine();
        if (index < 0 || index >= clients.size()) {
            System.out.println("Cliente inválido.");
            return null;
        }
        return clients.get(index);
    }

    private Product selectProduct() {
        List<Product> products = productManager.getAllProducts();
        if (products.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return null;
        }
        System.out.println("--- Selecione o produto ---");
        for (int i = 0; i < products.size(); i++) {
            System.out.println(i + " - " + products.get(i).getName() + " (Estoque: " + products.get(i).getStock() + ")");
        }
        System.out.print("Número do produto: ");
        int index = scanner.nextInt();
        scanner.nextLine();
        if (index < 0 || index >= products.size()) {
            System.out.println("Produto inválido.");
            return null;
        }
        return products.get(index);
    }

    private void addProductToCart() {
        Client client = selectClient();
        if (client == null) return;

        Product product = selectProduct();
        if (product == null) return;

        System.out.print("Quantidade: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        if (quantity <= 0) {
            System.out.println("Quantidade inválida.");
            return;
        }
        if (product.getStock() < quantity) {
            System.out.println("Quantidade indisponível no estoque.");
            return;
        }

        client.getCart().addItem(product, quantity);
        System.out.println("Produto adicionado ao carrinho.");
    }

    private void removeProductFromCart() {
        Client client = selectClient();
        if (client == null) return;

        if (client.getCart().isEmpty()) {
            System.out.println("Carrinho vazio.");
            return;
        }

        List<ItemPurchase> items = client.getCart().getItems();
        System.out.println("--- Itens no carrinho ---");
        for (int i = 0; i < items.size(); i++) {
            System.out.println(i + " - " + items.get(i).getProduct().getName() + " x " + items.get(i).getQuantity());
        }
        System.out.print("Número do item para remover: ");
        int index = scanner.nextInt();
        scanner.nextLine();

        if (index < 0 || index >= items.size()) {
            System.out.println("Índice inválido.");
            return;
        }
        Product productToRemove = items.get(index).getProduct();
        client.getCart().removeItem(productToRemove);
        System.out.println("Produto removido do carrinho.");
    }

    private void showCart() {
        Client client = selectClient();
        if (client == null) return;

        client.getCart().showCart();
    }

    private void finalizePurchase() {
        Client client = selectClient();
        if (client == null) return;

        if (client.getCart().isEmpty()) {
            System.out.println("Carrinho vazio. Não é possível finalizar compra.");
            return;
        }

        for (ItemPurchase item : client.getCart().getItems()) {
            Product p = item.getProduct();
            int newStock = p.getStock() - item.getQuantity();
            if (newStock < 0) {
                System.out.println("Estoque insuficiente para o produto: " + p.getName());
                return;
            }
        }
        for (ItemPurchase item : client.getCart().getItems()) {
            Product p = item.getProduct();
            p.setStock(p.getStock() - item.getQuantity());
        }

        Purchase purchase = new Purchase(client);
        purchaseManager.addPurchase(purchase);

        System.out.println("Compra finalizada com sucesso!");
        purchase.showPurchase();
    }
}
