package store.admin.invoice;

import java.util.List;

import store.users.CartProduct;

public class Invoice {
	private int id;
	private int customerId;
	private List<CartProduct> items;

	public Invoice() {
		super();
	}

	public Invoice(int id, int customerId, List<CartProduct> items) {
		super();
		this.id = id;
		this.customerId = customerId;
		this.items = items;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public List<CartProduct> getItems() {
		return items;
	}

	public void setItems(List<CartProduct> items) {
		this.items = items;
	}
	
	public double getTotalAmount() {
		double total = 0;
		for ( CartProduct item : items) {
			total += item.totalPrice();
		}
		return total;
	}
	
	public void display() {
		System.out.println("Hóa đơn ID: " + id + " | Khách hàng ID: " + customerId);
		for (CartProduct item : items) {
			item.display();
		}
		System.out.printf("Tổng tiền: %.2f %n ", getTotalAmount());
	}

}
