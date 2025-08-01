package model;

public class CommonClient extends Client {
	 public CommonClient(String name, String email) {
	        super(name, email);
	    }

	    @Override
	    public double applyDiscount(double total) {
	        return total; 
	    }
}
