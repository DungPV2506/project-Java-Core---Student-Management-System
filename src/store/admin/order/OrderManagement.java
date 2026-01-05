package store.admin.order;

import java.util.ArrayList;
import java.util.List;

public class OrderManagement {
	private static List<Order> orders = new ArrayList<>();
	private static int autoId = 1;

	public static void addOrder(Order order) {
//		order = new Order(autoId++, order.getCustomerName(), order.getCustomerPhone(), order.getItems(), order.getTotalAmount());
		orders.add(order);
		autoId++;
	}

	public static List<Order> getOrders() {
		return orders;
	}
	
	public static int getNextAutoId() {
		return autoId;
	}

	public static void display() {
		System.out.println("\n\t==== DANH SÁCH HÓA ĐƠN ====");
		for (Order order : orders) {
			order.display();
		}
	}
	
	// XÓa đơn hàng
	public static boolean deleteOrderbyId(int id) {
		for ( int i = 0; i < orders.size(); i++) {
			if (orders.get(i).getId() == id) {
				orders.remove(i);
				return true;
			}
		}
		return false;
	}
	
	
	// Tổng doanh thu khách hàng
	public static double getTotal() {
		double total = 0;
		for ( Order order : orders) {
			total += order.getTotalAmount();
		}
		return total;
	}
	
	// tính ds theo tên khách hàng
	public static double getRevenueByCustomer(String key) {
		double total = 0;
		for ( Order order : orders) {
			if ( order.getCustomerName().equalsIgnoreCase(key) || order.getCustomerPhone().equalsIgnoreCase(key)) {
				total += order.getTotalAmount();
			}
		}
		return total;
	}
	
	// Ds tính theo từng sản phẩm
}
