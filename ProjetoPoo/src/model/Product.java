package model;

public class Product {
	
	private String name;
	private double price;
	private Integer stock;
	
	public Product(String name, double price, Integer stock) {
		this.name = name;
		this.price = price;
		this.stock = stock;
	}
	
	public String getName() {
		return name;
	}
	
	public double getPrice() {
		return price;
	}
	
	public Integer getStock() {
		return stock;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void setPrice(double price) {
		this.price = price;
	}
	
	public void setStock(Integer stock) {
		this.stock = stock;
	}
	
	public String toString() {
	    return "Produto: " + name + "\n" 
	           + "Valor: " + "R$" + price + "\n" 
	           + "Estoque: " + stock + "\n------------------";
	}

}
