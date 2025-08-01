package main;

import menu.CartMenu;
import menu.ClientMenu;
import service.ClientManager;
import service.ProductManager;
import service.PurchaseManager;
import menu.ProductMenu;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ClientManager clientManager = new ClientManager();
        ClientMenu clientMenu = new ClientMenu(clientManager);

        ProductManager productManager = new ProductManager();
        ProductMenu productMenu = new ProductMenu(productManager);
        
        PurchaseManager purchaseManager = new PurchaseManager();
        CartMenu cartMenu = new CartMenu(clientManager, productManager, purchaseManager);

        int option;
        do {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1 - Menu de Clientes");
            System.out.println("2 - Menu de Produtos");
            System.out.println("3 - Menu do Carrinho");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1:
                    clientMenu.show();
                    break;
                case 2:
                    productMenu.show();
                    break;
                case 3:
                    cartMenu.show();
                    break;
                case 0:
                    System.out.println("Encerrando aplicação...");
                    break;
                default:
                    System.out.println("Opção inválida, tente novamente.");
            }
        } while (option != 0);

        scanner.close();
    }
}
