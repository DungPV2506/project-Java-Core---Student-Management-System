package store.users;

import store.admin.product.Product;
import store.admin.product.ProductManagement;

public class CartProduct {
	private int productId;
	private int quantity;
	

	public CartProduct() {
		super();
	}

	public CartProduct(int productId, int quantity) {
		super();
		this.productId = productId;
		this.quantity = quantity;
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
	
	public void display() {
		Product product = ProductManagement.getProductById(this.productId);
		double totalPrice = this.quantity * product.getPrice();
		
		System.out.printf("%-25s %,8d %,15.2f %,15.2f %n", product.getName(), this.quantity, product.getPrice(), totalPrice);
	}
	
	
	public double totalPrice() {
		Product product = ProductManagement.getProductById(this.productId);
		return this.quantity * product.getPrice();
	}
	


}
