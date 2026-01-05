package store.admin.customer;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

import store.admin.category.Category;

public class CustomerManagement {
	private static List<Customer> customers = new ArrayList<Customer>();

	private static int autoId = 1;

	public static void init() {
		customers.add(new Customer(autoId++, "1001", "Văn Nam", "098123654"));
		customers.add(new Customer(autoId++, "1002", "Huy Mạnh ", "096236549"));
		customers.add(new Customer(autoId++, "1003", "Tùng An ", "0972664455"));
		customers.add(new Customer(autoId++, "1004", "Văn Bình ", "0995321564"));
	}

	static Scanner sc = new Scanner(System.in);

	public static void execute() {

		do {
			System.out.println("\n \t \t CẬP NHẬT THÔNG TIN KHÁCH HÀNG");
			System.out.println("Chon 1 chức năng quản lý:");
			System.out.println("\t1. Hiển thị danh sách khách hàng:");
			System.out.println("\t2. Thêm mới khách hàng");
			System.out.println("\t3. Sửa thông tin khách hàng :");
			System.out.println("\t4. Xóa thông tin khách hàng:");
			System.out.println("\t5. Sắp xếp lại danh sách");
			System.out.println("\t0. Quay lại");

			System.out.print("Lua chon cua ban:");
			int chon = Integer.parseInt(sc.nextLine());

			switch (chon) {
			case 1:
				display();
				break;
			case 2:
				add();
				break;
			case 3:
				edit();
				break;
			case 4:
				remove();
				break;
			case 5:
				sort();
				break;
			case 0:
				return;
			default:
				System.err.println("Lựa chọn của bạn không hợp lệ, hãy chọn lại:");
			}
		} while (true);
	}

	private static void display() {
		System.out.println("\t \t DANH SÁCH KHÁCH HÀNG:");
		System.out.printf("| %-3s | %-25s | %-30s %n", "STT", "Mã khách hàng", "Tên khách hàng");

		for (Customer Customer : customers) {
			Customer.display();
		}

	}

	private static void add() {
		System.out.println("\n \t \t THÊM MỚI khách hàng:");
		System.out.println("\t Nhập tên khách hàng:");
		String name = sc.nextLine();

		// Kiểm tra tên không được để trống
		if (name == null || name.length() <= 0) {
			System.out.println("\t Tên khách hàng không được trống:");
			return;
		}

		// tạo 1 đối tượng khách hàng
		Customer customer = new Customer();
		String code = "" + (10000 + autoId);
		customer.setId1(autoId++);
		customer.setCode(code);
		customer.setName1(name);
		customers.add(customer);
		System.out.println(" \t Thêm mới khách hàng thành công: ");

	}

	private static void edit() {
		System.out.println("\n \t \t SỬA THÔNG TIN khách hàng:");

		System.out.println("\t Nhập mã khách hàng:");
		String code = sc.nextLine();

		// Tìm xem khách hàng có trong ds không?
		int index1 = findCustomerByCode(code);
		if (index1 == -1) {
			System.out.println("\t khách hàng không có trong danh sách:");
			return;
		}

		// Tìm xem khách hàng có trong danh sách không?
		System.out.println("\t Nhập tên khách hàng mới:");
		String name = sc.nextLine();

		// Kiểm tra tên không được để trống
		if (name == null || name.length() <= 0) {
			System.out.println("\t Tên khách hàng không được trống:");
			return;
		}

		// Thay tên cũ bằng tên mới
		customers.get(index1).setName1(name);
		System.out.println("\t Sửa tên khách hàng thành công:");

	}

	private static void remove() {
		System.out.println("\n \t \t XÓA THÔNG TIN khách hàng:");

		System.out.println("\t Nhập mã khách hàng:");
		String code = sc.nextLine();

		// Tìm xem khách hàng có trong ds không?
		int index = findCustomerByCode(code);
		if (index == -1) {
			System.out.println("\t Khách hàng không có trong danh sách:");
			return;
		}

		customers.remove(index);
		System.out.println("\t XÓa khách hàng thành công:");

	}

	private static void sort() {
		Collections.sort(customers, new Comparator<Customer>() {

			@Override
			public int compare(Customer o1, Customer o2) {
				return o1.getName1().compareToIgnoreCase(o2.getName1());
			}

		});
		System.out.println(" Đã sắp xếp theo danh sach theo tên, bấm 1 để xem:");
	}

	// trim: cắt khoảng trắng 2 đầu của 1 chuỗi
	public static int findCustomerByCode(String code) {
		for (int index = 0; index < customers.size(); index++) {
			if (customers.get(index).getCode().trim().equalsIgnoreCase(code.trim())) {
				return index;
			}
		}
		return -1;
	}

	// Tìm theo ID
	public static int findCustomerById(int id) {
		for (int index = 0; index < customers.size(); index++) {
			if (customers.get(index).getId1() == id) {
				return index;
			}
		}
		return -1;
	}

	// Tìm theo tên
	public static String getNameById(int id) {
		for (Customer customer : customers) {
			if (customer.getId1() == id) {
				return customer.getName1();
			}
		}
		return null;
	}

	
	public static String getPhoneById(int id) {
		for (Customer customer : customers) {
			if ( customer.getId1() == id) {
				return customer.getPhone();
			}
		}
		return null;
	}
	
	
	public CustomerManagement() {
		super();
	}

	public static List<Customer> getCustomers() {
		return customers;
	}

	public static void setCustomers(List<Customer> customers) {
		CustomerManagement.customers = customers;
	}

	public static int getAutoId() {
		return autoId;
	}

	public static void setAutoId(int autoId) {
		CustomerManagement.autoId = autoId;
	}

}
