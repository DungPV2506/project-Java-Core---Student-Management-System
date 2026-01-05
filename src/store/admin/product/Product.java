package store.admin.product;

import java.util.Scanner;

import store.admin.category.CategoryManagement;

public class Product {
	private int id;
	private int categoryId;

	public Product(int id, int categoryId, String code, String name, double price, Scanner sc) {
		super();
		this.id = id;
		this.categoryId = categoryId;
		this.code = code;
		this.name = name;
		this.price = price;
		this.sc = sc;
	}

	private String code;
	private String name;
	private double price;

	public void display() {
		String categoryName = CategoryManagement.getNameById(this.categoryId);
		System.out.printf("%3d %-15s %-25s %-20s %-15.2f %n", this.id, this.categoryId, this.code, this.name,
				this.price);
	}

	Scanner sc = new Scanner(System.in);

	public void edit() {
		do {
			System.out.println("Chọn 1 thông tin sản phẩm cần sửa:");
			System.out.println("\t1. Sửa mã sản phẩm:");
			System.out.println("\t2. Sửa tên sản phẩm:");
			System.out.println("\t3. Sửa giá bán sản phẩm:");
			System.out.println("\t4. Xem lại sản phẩm đã sửa::");
			System.out.println("\t0. Quay lai");

			System.out.print("Lựa chọn của bạn là?:");
			int chon = Integer.parseInt(sc.nextLine());

			switch (chon) {
			case 1:
				editCode();
				break;
			case 2:
				editName();
				break;
			case 3:
				editPrice();
				break;
			case 4:
				display();
				break;
			case 0:
				return;
			default:
				System.err.println("Lựa chọn của bạn không đúng,, chọn lại");
			}
		} while (true);
	}

	
	// Hàm sửa mã sản phẩm:
	private void editCode() {
		System.out.println(" \t Nhập mã sản phẩm mới: ");
		String newCode = sc.nextLine().trim();
		
		if ( newCode.isEmpty()) {
			System.out.println("\t Mã sản phẩm không được để trống:");
			return;
		}
		
		int index = ProductManagement.findProductByCode(newCode);
		if ( index != -1) {
			System.out.println("\t Mã sản phẩm đã tồn tại, Chọn mã mới:");
			return;
		}
		
		this.code = newCode;
		System.out.println("\t Sữa mã sản phẩm thành công:");
		
		
	}
	
	// Hàm sửa tên sản phẩm
	private void editName() {
		System.out.println("\t Nhập tên sản phẩm:");
		String name = sc.nextLine();

		// kiểm tra tên không được để trống
		if (name == null || name.length() < 0) {
			System.out.println("Tên không được để trống, nhập lại:");
			return;
		}

		// Kiểm tra xem tên sản phẩm có trùng nhau hay không
		int index = ProductManagement.findProductByName(name);
		if (index != -1) {
			System.out.println(" \t Tên sản phẩm đã tồn tại, nhập mới:");
			return;
		}
		this.name = name;
		System.out.println("\t Sửa tên sản phẩm thành công:");
	
	}
	
	// Hàm sửa giá bán
	private void editPrice() {
		System.out.println(" \t Giá bán mới sản phẩm:  ");
		double price = Double.parseDouble(sc.nextLine());
		
		if ( price <= 0) {
			System.out.println("\t Giá bán mới phải lớn hơn 0:");
			return;
		}
		this.price = price;
		System.out.println("Sửa giá bán sản phẩm thành công:");
	}
	
	
	

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	private void remove() {
		// TODO Auto-generated method stub

	}

	private void sort() {
		// TODO Auto-generated method stub

	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getDecimal() {
		return price;
	}

	public void setDecimal(double decimal) {
		this.price = price;
	}

	public int getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}

	public Product(int id, int categoryId, String code, String name, double price) {
		super();
		this.id = id;
		this.categoryId = categoryId;
		this.code = code;
		this.name = name;
		this.price = price;
	}

	public Product() {
		super();
	}
}
