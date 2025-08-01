package service;

import java.util.ArrayList;
import java.util.List;
import model.Product;

public class ProductManager {
	private List<Product> products;

	public ProductManager() {
		this.products = new ArrayList<Product>();
	}

	public void addProduct(Product product) {
		products.add(product);
	}

	public List<Product> getAllProducts() {
		return products;
	}

	public void setProducts(List<Product> products) {
		this.products = products;
	}
	
	public boolean removeProductByIndex(int index) {
	    if (index >= 0 && index < products.size()) {
	        products.remove(index);
	        return true;
	    }
	    return false;
	}
}
