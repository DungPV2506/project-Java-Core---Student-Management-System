package store.admin.order;

import java.util.ArrayList;
import java.util.List;

import store.admin.customer.CustomerManagement;
import store.users.Cart;
import store.users.CartProduct;

public class Order {
	private int id;
	private int customerId;
	private String customerName;
	private String customerPhone;
	private List<CartProduct> items;
	private double totalAmount;

	public Order(int id, String customerName, String customerPhone, List<CartProduct> items, double totalAmount) {
		this.id = id;
		this.customerName = customerName;
		this.customerPhone = customerPhone;
		this.items = items;
		this.totalAmount = totalAmount;
	}

	public Order(int id, Cart cart) {
		this.id = id;
		this.customerId = cart.getCustomerId();
		this.customerName = CustomerManagement.getNameById(customerId);
		this.customerPhone = CustomerManagement.getPhoneById(customerId);
		this.items = new ArrayList<>(cart.getCartProducts());
		this.totalAmount = cart.totalCartPrice();
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCustomerPhone() {
		return customerPhone;
	}

	public void setCustomerPhone(String customerPhone) {
		this.customerPhone = customerPhone;
	}

	public List<CartProduct> getItems() {
		return items;
	}

	public void setItems(List<CartProduct> items) {
		this.items = items;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getId() {
		return id;
	}

	public void display() {
		System.out.println("\n\t======== HÓA ĐƠN BÁN HÀNG ========");
		System.out.println("Mã hóa đơn: " + id);
		System.out.println("Khách hàng: " + customerName);
		System.out.println("Số điện thoại: " + customerPhone);
		System.out.println("\nDanh sách sản phẩm:");
		System.out.printf("%-25s %8s %-15s %-15s %n", "Tên sản phẩm", "Số lượng", "Đơn giá", "Thành tiền");
		for (CartProduct cp : items) {
			cp.display();
		}
		System.out.printf("TỔNG CỘNG: %,2f VNĐ%n", totalAmount);
		System.out.println("=====================================\n");
	}
	
	
	

}
