package menu;

import java.util.List;
import java.util.Scanner;
import model.Product;
import service.ProductManager;

public class ProductMenu {
    private Scanner scanner = new Scanner(System.in);
    private ProductManager productManager;

    public ProductMenu(ProductManager productManager) {
        this.productManager = productManager;
    }

    public void show() {
        int option;
        do {
            System.out.println("\n--- MENU DE PRODUTOS ---");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Remover produto");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            option = scanner.nextInt();
            scanner.nextLine();
            switch (option) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    listProducts();
                    break;
                case 3:
                    removeProduct();
                    break;
                case 0:
                    System.out.println("Saindo do menu de produtos...");
                    break;
                default:
                    System.out.println("Opção inválida, tente novamente.");
            }
        } while (option != 0);
    }

    private void addProduct() {
        System.out.print("Nome do produto: ");
        String name = scanner.nextLine();

        System.out.print("Preço: ");
        double price = scanner.nextDouble();

        System.out.print("Estoque: ");
        int stock = scanner.nextInt();
        scanner.nextLine();

        Product product = new Product(name, price, stock);
        productManager.addProduct(product);
        System.out.println("Produto cadastrado com sucesso!");
    }

    private void listProducts() {
        if (productManager.getAllProducts().isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
        } else {
            System.out.println("\n--- PRODUTOS CADASTRADOS ---");
            for (Product product : productManager.getAllProducts()) {
                System.out.println(product);
            }
        }
    }
    
    private void removeProduct() {
        if (productManager.getAllProducts().isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }

        System.out.println("\n--- PRODUTOS CADASTRADOS ---");
        List<Product> products = productManager.getAllProducts();
        for (int i = 0; i < products.size(); i++) {
            Product product = products.get(i);
            System.out.println(i + " - " + product.getName());
        }

        System.out.print("Digite o número do produto que deseja remover: ");
        int index = scanner.nextInt();
        scanner.nextLine();

        boolean removed = productManager.removeProductByIndex(index);

        if (removed) {
            System.out.println("Produto removido com sucesso!");
        } else {
            System.out.println("Índice inválido. Nenhum produto foi removido.");
        }
    }
}
