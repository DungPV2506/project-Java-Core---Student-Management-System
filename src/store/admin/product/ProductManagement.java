package store.admin.product;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

import store.admin.category.Category;
import store.admin.category.CategoryManagement;
import store.users.CartProduct;

public class ProductManagement {
	static Scanner sc = new Scanner(System.in);

	private static List<Product> products = new ArrayList<Product>();

	private static int autoId = 1;

	public static void init() {
		products.add(new Product(autoId++, 10, "101", "Áo phông nam", 2000));
		products.add(new Product(autoId++, 20, "202", "Áo sơ mi nam", 4000));
		products.add(new Product(autoId++, 40, "404", "Thắt lưng", 2000));
		products.add(new Product(autoId++, 10, "102", "Áo phông trơn", 2000));
		products.add(new Product(autoId++, 30, "301", "Quần âu hàn", 2000));
		products.add(new Product(autoId++, 20, "201", "Áo sơ mi nữ", 2000));
	}

	public static void execute() {

		do {
			System.out.println("\n \t \t CẬP NHẬT THÔNG TIN SẢN PHẨM");
			System.out.println("Chon 1 chức năng quản lý:");
			System.out.println("\t1. Hiển thị danh sách:");
			System.out.println("\t2. Thêm mới sản phẩm");
			System.out.println("\t3.  Sửa thông tin sản phẩm:");
			System.out.println("\t4.  Xóa thông tin sản phẩm:");
			System.out.println("\t5.  Sắp xếp sản phẩm:");
			System.out.println("\t6.  Tìm kiếm theo chủng loại:");
			System.out.println("\t7.  Tìm kiếm theo sản phẩm::");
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
			case 6:
				System.out.println("\t Nhập tên chủng loại cần tìm:");
				int categoryId = Integer.parseInt(sc.nextLine());
				searchById(categoryId);
				break;
			case 7:
				System.out.println("\t Nhập tên sản phẩm cần tìm:");
				String key = sc.nextLine();
				searchByName(key);
				break;
			case 0:
				return;
			default:
				System.err.println("Lựa chọn không hợp lệ, chọn lại");
			}
		} while (true);
	}

	public static List<Product> getProducts() {
		return products;
	}

	public static void setProducts(List<Product> products) {
		ProductManagement.products = products;
	}

	public static int getAutoId() {
		return autoId;
	}

	public static void setAutoId(int autoId) {
		ProductManagement.autoId = autoId;
	}

	public ProductManagement() {
		super();
	}

	public static void display() {
		System.out.println("\t \t DANH SÁCH SẢN PHẨM: ");
		System.out.printf("%3s %-20s %-30s %-30s %-15s %n", "ID", "Mã chủng loại", "Mã sản phẩm", "Tên sản phẩm",
				"Giá bán");
		for (Product product : products) {
			product.display();
		}
	}

	private static void add() {
		System.err.println("\t \t THÊM MỚI SẢN PHẨM:");
		System.out.println("\t Chọn mã chủng loại ( nhập mã chủng loại:)");
		String categoryCode = sc.nextLine();

		// Tìm chủng loại xem đã tồn tại chưa
		int index1 = CategoryManagement.findCategoryByCode(categoryCode);
		if (index1 == -1) {
			System.out.println("Chủng loại sản phẩm chưa có, chọn lại:");
			return;
		}

		// Lấy category ID
		int categoryId = CategoryManagement.getCategoryIdByCode(categoryCode);
		if (categoryId == -1) {
			System.out.println("Không tìm thấy mã chủng loại:");
			return;
		}

		System.out.println("Nhập mã sản phẩm:");
		String productCode = sc.nextLine();

		System.out.println("\t Nhập tên sản phẩm:");
		String name = sc.nextLine();

		// Kiểm tra xem tên có để trống không
		if (name == null || name.length() < 0) {
			System.out.println("\t tên không được để trống:");
			return;
		}

		// Kiểm tra tên chủng loại có trùng nhau không
		for (Product product : products) {
			if (product.getName().equalsIgnoreCase(name)) {
				System.out.println("Tên sản phẩm đã tồn tại: ");
				return;
			}
		}

		// Giá bán
		System.out.println(" \t Giá bán sản phẩm:");
		double price = Double.parseDouble(sc.nextLine());

		if (price <= 0) {
			System.out.println("\t Giá bán phải là số dương:");
			return;
		}

		Product product = new Product(autoId++, categoryId, productCode, name, price);
		products.add(product);
		System.out.println("\t \t Thêm mới sản phẩm thành công:");

	}

	private static void edit() {
		System.out.println("\t \t Sửa thông tin sản phẩm:");

		System.out.print("\t Nhập mã sản phẩm:");
		String code = sc.nextLine();

		// Tìm xem mã sp có trong ds chưa
		int index1 = findProductByCode(code);
		if (index1 == -1) {
			System.out.println("\t Sản phẩm không có trong danh sách:");
			return;
		}
		products.get(index1).edit();
		System.out.println("\t sửa sản phẩm thành công:");

	}

	private static void remove() {
		System.out.println("\t Nhập mã sản phẩm cần xóa:");
		String code = sc.nextLine().trim();

		// Kiểm tra xem mã sản phẩm có chưa
		int index = findProductByCode(code);
		if (index == -1) {
			System.out.println("\t Sản phẩm không có trong danh sách, chọn lại:");
			return;
		}
		products.remove(index);
		System.out.println("\t Đã xóa sản phẩm thành công:");

	}

	private static void sort() {
		Collections.sort(products, new Comparator<Product>() {
			@Override
			public int compare(Product o1, Product o2) {
				return o1.getName().compareToIgnoreCase(o2.getName());
			}
		});
		System.out.println("\tDa sap xep DS, bam 1 de xem lai");

	}

	// Hàm tìm kiếm theo chủng loại
	public static void searchById(int categoryId) {
		boolean found = false;
		for (Product product : ProductManagement.products) {
			if (product.getCategoryId() == categoryId) {
				product.display();
				found = true;
			}
		}
		if (!found) {
			System.out.println("\t Không có chủng loại nào ở đây:");
		}

	}

	// Hàm tìm kiếm theo tên sản phẩm:
	public static void searchByName(String key) {
		boolean found = false;

		System.out.printf("\n%-5s %-20s %-30s %-30s %-15s\n", "ID", "Mã chủng loại", "Mã sản phẩm", "Tên sản phẩm",
				"Giá bán");

		for (Product product : products) {
			if (product.getName().toLowerCase().contains(key.toLowerCase())) {
				product.display();
				found = true;
			}
		}
		if (!found) {
			System.out.println("\t Không có tên sản phẩm nào ở đây:");
		}
	}

	// 1: tìm theo tên:
	public static int findProductByName(String name) {
		for (int index = 0; index < products.size(); index++) {
			if (products.get(index).getName().trim().equalsIgnoreCase(name.trim())) {
				return index;
			}
		}
		return -1;
	}

	// Tìm theo mã
	public static int findProductByCode(String code) {
		for (int index = 0; index < products.size(); index++) {
			if (products.get(index).getCode().trim().equalsIgnoreCase(code.trim())) {
				return index;
			}
		}
		return -1;
	}

	public static Product getProductById(int id) {
		for (Product product : products) {
			if (product.getId() == id) {
				return product;
			}
		}
		return new Product();
	}
	
	public static Product getProductByCode(String code) {
		for (Product product : products) {
			if (product.getCode().equals(code)) {
				return product;
			}
		}
		
		return null;
	}

}
