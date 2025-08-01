package service;

import java.util.ArrayList;
import java.util.List;
import model.Purchase;

public class PurchaseManager {
    private List<Purchase> purchases;

    public PurchaseManager() {
        this.purchases = new ArrayList<Purchase>();
    }

    public void addPurchase(Purchase purchase) {
        purchases.add(purchase);
    }

    public List<Purchase> getAllPurchases() {
        return purchases;
    }

    public boolean isEmpty() {
        return purchases.isEmpty();
    }
}
