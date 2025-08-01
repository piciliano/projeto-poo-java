package model;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private List<ItemPurchase> items;

    public Cart() {
        this.items = new ArrayList<ItemPurchase>();
    }

    public void addItem(Product product, int quantity) {
        for (ItemPurchase item : items) {
            if (item.getProduct().equals(product)) {
                item.setQuantity(item.getQuantity() + quantity);
                return;
            }
        }
        items.add(new ItemPurchase(product, quantity));
    }

    public void removeItem(Product product) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getProduct().equals(product)) {
                items.remove(i);
                break; 
            }
        }
    }

    public void clear() {
        items.clear();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public List<ItemPurchase> getItems() {
        return items;
    }

    public double getTotal() {
        double total = 0;
        for (ItemPurchase item : items) {
            total += item.getSubtotal();
        }
        return total;
    }

    public void showCart() {
        if (items.isEmpty()) {
            System.out.println("Carrinho vazio.");
            return;
        }

        System.out.println("\n--- Carrinho ---");
        for (ItemPurchase item : items) {
            System.out.println("Produto: " + item.getProduct().getName());
            System.out.println("Quantidade: " + item.getQuantity());
            System.out.println("Subtotal: R$ " + String.format("%.2f", item.getSubtotal()));
            System.out.println("----------------------------");
        }
        System.out.println("Total: R$ " + String.format("%.2f", getTotal()));
    }
}
