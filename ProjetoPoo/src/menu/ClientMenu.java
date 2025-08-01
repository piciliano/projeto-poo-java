package menu;

import java.util.List;
import java.util.Scanner;
import model.Client;
import model.ClientVip;
import model.CommonClient;
import service.ClientManager;

public class ClientMenu {
    private Scanner scanner = new Scanner(System.in);
    private ClientManager clientManager;

    public ClientMenu(ClientManager clientManager) {
        this.clientManager = clientManager;
    }

    public void show() {
        int option;
        do {
            System.out.println("\n--- MENU DE CLIENTES ---");
            System.out.println("1 - Cadastrar cliente");
            System.out.println("2 - Listar clientes");
            System.out.println("3 - Remover cliente");
            System.out.println("0 - Voltar");
            System.out.print("Escolha uma opção: ");

            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1:
                    addClient();
                    break;
                case 2:
                    listClients();
                    break;
                case 3:
                    removeClient();
                    break;
                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;
                default:
                    System.out.println("Opção inválida, tente novamente.");
            }
        } while (option != 0);
    }

    private void addClient() {
        System.out.print("Nome do cliente: ");
        String name = scanner.nextLine();

        System.out.print("Email do cliente: ");
        String email = scanner.nextLine();

        System.out.print("Cliente VIP? (S/N): ");
        String vipInput = scanner.nextLine();

        Client client;
        if (vipInput.equalsIgnoreCase("S")) {
            client = new ClientVip(name, email);
        } else {
            client = new CommonClient(name, email);
        }

        clientManager.addClient(client);
        System.out.println("Cliente cadastrado com sucesso!");
    }

    private void listClients() {
        if (clientManager.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
        } else {
            System.out.println("\n--- CLIENTES CADASTRADOS ---");
            for (Client client : clientManager.getAllClients()) {
                System.out.println(client);
            }
        }
    }
    
    private void removeClient() {
        if (clientManager.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }

        System.out.println("\n--- CLIENTES CADASTRADOS ---");
        List<Client> clients = clientManager.getAllClients();
        for (int i = 0; i < clients.size(); i++) {
            System.out.println(i + " - " + clients.get(i));
        }

        System.out.print("Digite o número do cliente que deseja remover: ");
        int index = scanner.nextInt();
        scanner.nextLine();

        boolean removed = clientManager.removeClientByIndex(index);

        if (removed) {
            System.out.println("Cliente removido com sucesso!");
        } else {
            System.out.println("Índice inválido. Nenhum cliente foi removido.");
        }
    }
}
