package store.users;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import store.admin.customer.Customer;
import store.admin.customer.CustomerManagement;
import store.admin.order.Order;
import store.admin.order.OrderManagement;
import store.admin.product.Product;
import store.admin.product.ProductManagement;

public class Cart {
	private int id;
	private int customerId;
	private int customerPhoneId;
	private List<CartProduct> cartProducts = new ArrayList<CartProduct>();

	public Cart() {
		super();
	}

	public int getCustomerPhoneId() {
		return customerPhoneId;
	}

	public void setCustomerPhoneId(int customerPhoneId) {
		this.customerPhoneId = customerPhoneId;
	}

	public Cart(int id, int customerId, List<CartProduct> cartProducts) {
		super();
		this.id = id;
		this.customerId = customerId;
		this.cartProducts = cartProducts;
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

	public List<CartProduct> getCartProducts() {
		return cartProducts;
	}

	public void setCartProducts(List<CartProduct> cartProducts) {
		this.cartProducts = cartProducts;
	}

	// Tính tổng tiền giỏ hàng
	public double totalCartPrice() {
		double total = 0;
		for (CartProduct cartProduct : this.cartProducts) {
			total += cartProduct.totalPrice();
		}
		return total;
	}

	// Hiển thị giỏ hàng
	public void display() {
		System.out.println(" \t \t GIỎ HÀNG CỦA BẠN:");
		String customerName = CustomerManagement.getNameById(customerId);
		System.out.println("\t Khách hàng: " + customerName);

		System.out.println("\t Danh sách sản phẩm:");
		System.out.printf("%-25s %8s %-15s %-15s %n", "Tên sản phẩm", "Số lương", "Đơn giá", "Thành tiền");

		for (CartProduct cartProduct : cartProducts) {
			cartProduct.display();
		}
		System.out.printf("\t Cộng thành tiền: %,2f %n", totalCartPrice());
	}

	// Thêm hàng vào giỏ
	Scanner sc = new Scanner(System.in);

	public void add() {
		System.out.println("\t THÊM HÀNG VÀO GIỎ:");
		System.out.println("\t Nhập mã sản phẩm:");
		String code = sc.nextLine();

		// Kiểm tra xem sản phẩm có trong ds sản phẩm không
		int index = ProductManagement.findProductByCode(code);
		if (index == -1) {
			System.out.println("\t Sản phẩm không có trong hệ thống:");
			return;
		}
		System.out.print("\t Nhập số lượng muốn mua:");
		int quantity = Integer.parseInt(sc.nextLine());
		if (quantity < 1) {
			System.out.println("\t Số lượng không hợp lệ:");
			return;
		}

		// thêm sản phẩm vào giỏ hàng
		// Kiểm tra xem sản phẩm đã có trong giỏ chưa
		// Lấy sản phẩm:
		Product product = ProductManagement.getProducts().get(index);
		int index1 = findCartProductById(product.getId());
		if (index1 == -1) { // Sản phẩm chưa cos trong giỏ
			CartProduct cartProduct = new CartProduct(product.getId(), quantity);
			this.cartProducts.add(cartProduct);
		} else { // Sản phẩm đã có trong giỏ hàng
			// Tính tổng số lượng cũ và mới thêm
			int totalQuantity = this.cartProducts.get(index1).getQuantity() + quantity;
			this.cartProducts.get(index1).setQuantity(totalQuantity);
		}
		System.out.println("\t Đã thêm " + quantity + " " + product.getName() + " vào giỏ hàng");
	}

	public int findCartProductById(int id) {
		for (int index = 0; index < this.cartProducts.size(); index++) {
			if (this.cartProducts.get(index).getProductId() == id) {
				return index;
			}
		}
		return -1;
	}

	public void edit() {
		System.out.println("\t\t SỬA THÔNG TIN SẢN PHẨM TRONG GIỎ HÀNG:");
		System.out.print("\t Nhập mã sản phẩm cần sửa:");
		String code = sc.nextLine();

		// Kiểm tra sản phẩm có trong giỏ hàng hay không
		Product product = ProductManagement.getProductByCode(code);

		if (product == null) {
			System.out.println("\t Mã sản phẩm chưa đúng:");
		}

		int index = findCartProductById(product.getId());

		if (index == -1) {
			System.out.println("\t Sản phẩm chưa có trong giỏ hàng:");
			return;
		}

		System.out.print("\t Nhập số lượng muốn mua:");
		int quantity = Integer.parseInt(sc.nextLine());
		if (quantity < 1) {
			System.out.println("\t SỐ lượng không hợp lệ");
			return;
		}
		this.cartProducts.get(index).setQuantity(quantity);
		System.out.println("Sửa thông tin trong giỏ hàng thành công:");
	}

	public void remove() {
		System.out.println("\t \t XÓA SẢN PHẨM TRONG GIỎ HÀNG:");

		System.out.print("Nhập mã sản phẩm cần xóa:");
		String code = sc.nextLine();

		Product product = ProductManagement.getProductByCode(code);

		if (product == null) {
			System.out.println("\t Mã sản phẩm chưa đúng:");
			return;
		}
		int index = findCartProductById(product.getId());
		if (index == -1) {
			System.out.println("\t Sản phẩm không có trong giỏ hàng:");
			return;
		}
		this.cartProducts.remove(index);
		System.out.println("\t Đã xóa sản phẩm trong giỏ hàng:");
	}

	public void checkout() {
		System.out.println("\t Thanh toán giỏ hàng:");

		if (cartProducts.size() <= 0) {
			System.out.println("\t Bạn chưa có sản phẩm nào trong giỏ hàng:");
			return;
		}

		System.out.print(" Bạn đã có (Bấm 1) tài khoản hay chưa có ( Bấm 0 ):");
		int chon = Integer.parseInt(sc.nextLine());

		int customerId;

		if (chon == 1) {
			System.out.print("\t Nhập mã khách hàng:");
			String code = sc.nextLine();

			// Kiểm tra khách hàng:
			int cusIndex = CustomerManagement.findCustomerByCode(code);
			if (cusIndex == -1) {
				System.out.println("\t MÃ khách hàng chưa đúng:");
				return;
			}
			customerId = CustomerManagement.getCustomers().get(cusIndex).getId1();

		} else {
			// Chưa có tài khoản
			System.out.println("\t Nhập họ tên khách hàng:");
			String name = sc.nextLine();

			if (name == null || name.trim().length() == 0) {
				System.out.println("\t Tên không được để trống:");
				return;

			}

			// Thên khách hàng vào danh sách
			// tạo 1 đối tượng khách hàng
			Customer customer = new Customer();
			int autoId = CustomerManagement.getAutoId();
			customerId = autoId;
			String code = "" + (10000 + autoId);
			customer.setId1(autoId++);
			customer.setCode(code);
			customer.setName1(name);
			CustomerManagement.getCustomers().add(customer);
			CustomerManagement.setAutoId(autoId);
			System.out.println(" \t Thêm mới khách hàng thành công: ");

		}

		// thêm thông tin vào giỏ hàng
		this.customerId = customerId;
		this.id = CartManagement.autoId++;

		display();

		// Tính tổng tiền
		double total = 0;
		for (CartProduct cartproduct : cartProducts) {
			total += cartproduct.totalPrice();
		}

		// tạo hóa đơn từ giỏ hàng
		Order order = new Order(OrderManagement.getNextAutoId(), this);
		
		// Lưu hóa đơn
		OrderManagement.addOrder(order);
		System.out.println("\t Đơn hàng của bạn đã được lưu thành công!");
		System.out.println("\t Mã hóa đơn: " + order.getId());
		
		// Xóa giỏ hàng sau khi thanh toán
		this.cartProducts.clear();
		
	}
}
