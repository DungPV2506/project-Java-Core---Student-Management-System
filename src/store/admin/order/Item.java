package store.admin.order;

public class Item {
	private String name;
	private double price;
	private int quantity;
	
	
	// Tinhs tieen của 1 sản phẩm
	public double getTotalPrice() {
		return price * quantity;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public Item(String name, double price, int quantity) {
		super();
		this.name = name;
		this.price = price;
		this.quantity = quantity;
	}

	public Item() {
		super();
	}
}
