package model;

import java.util.Date;
import java.util.List;

public class Purchase {
    private Client client;
    private List<ItemPurchase> items;
    private double total;
    private Date purchaseDate;

    public Purchase(Client client) {
        this.client = client;
        this.items = client.getCart().getItems();
        this.purchaseDate = new Date();

        double sum = 0;
        for (ItemPurchase item : items) {
            sum += item.getSubtotal();
        }
        this.total = client.applyDiscount(sum);

        client.getCart().clear();
    }

    public Client getClient() {
        return client;
    }

    public List<ItemPurchase> getItems() {
        return items;
    }

    public double getTotal() {
        return total;
    }

    public Date getPurchaseDate() {
        return purchaseDate;
    }

    public void showPurchase() {
        System.out.println("Compra feita por: " + client.getName());
        System.out.println("Data: " + purchaseDate.toString());
        System.out.println("--- Itens ---");
        for (ItemPurchase item : items) {
            System.out.println(item.getProduct().getName() + " - Quantidade: " + item.getQuantity() + " - Subtotal: R$ " + String.format("%.2f", item.getSubtotal()));
        }
        System.out.println("Total com desconto: R$ " + String.format("%.2f", total));
        System.out.println("------------------------");
    }
}
