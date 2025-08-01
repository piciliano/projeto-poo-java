package model;

public abstract class Client {
    private String name;
    private String email;
    private Cart cart;

    public Client(String name, String email) {
        this.name = name;
        this.email = email;
        this.cart = new Cart();
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Cart getCart() {
        return cart;
    }

    public abstract double applyDiscount(double total);

    @Override
    public String toString() {
        return "Cliente: " + name + "\nEmail: " + email + "\n-------------";
    }
}
