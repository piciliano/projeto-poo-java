package service;

import java.util.ArrayList;
import java.util.List;
import model.Client;

public class ClientManager {
    private List<Client> clients;

    public ClientManager() {
        this.clients = new ArrayList<Client>();
    }

    public void addClient(Client client) {
        clients.add(client);
    }

    public List<Client> getAllClients() {
        return clients;
    }

    public void setClients(List<Client> clients) {
        this.clients = clients;
    }

    public boolean isEmpty() {
        return clients.isEmpty();
    }

    public boolean removeClientByIndex(int index) {
        if (index < 0 || index >= clients.size()) {
            return false;
        }
        clients.remove(index);
        return true;
    }
}
