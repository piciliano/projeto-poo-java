package model;

public class ClientVip extends Client {

    public ClientVip(String name, String email) {
        super(name, email);
    }

    @Override
    public double applyDiscount(double total) {
        return total * 0.9;
    }
}
