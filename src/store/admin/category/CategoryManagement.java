package store.admin.category;

import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class CategoryManagement {

	static Scanner sc = new Scanner(System.in);

	private static List<Category> categories = new ArrayList<Category>();

	private static int autoId = 1;

	public static void init() {
		categories.add(new Category(autoId++, "10", "Áo phông"));
		categories.add(new Category(autoId++, "20", "Áo sơ mi "));
		categories.add(new Category(autoId++, "30", "Quần âu "));
		categories.add(new Category(autoId++, "40", "Phụ kiện "));
	}

	public static void excute() {

		do {
			System.out.println("\n \t \t DANH SÁCH MÃ CHỦNG LOẠI SẢN PHẨM ");
			System.out.println(" Chon 1 chức năng cần thực hiện trong danh sách mã sản phẩm:");
			System.out.println("\t1.  Hiển thị danh sách: ");
			System.out.println("\t2.  Thêm mới mã chủng loại: ");
			System.out.println("\t3.  Sửa thông tin mã chủng loại: ");
			System.out.println("\t4.  Xóa thông tin mã sản phẩm:");
			System.out.println("\t5.  Sắp xếp mã sản phẩm: ");
			System.out.println("\t0. Quay lai");

			System.out.print("Lựa chọn của bạn trong mã sản phẩm là:");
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
				System.err.println("LỰA CHỌN KHÔNG HỢP LỆ, BẠN NÊN CHỌN LẠI:");
			}
		} while (true);
	}

	private static void display() {
		System.out.println("\t \t DANH SÁCH SẢN PHẨM:");
		System.out.printf("%3s %-10s %-30s %n", "ID", "Mã cung cấp", "Tên sản phẩm:");

		for (Category category : categories) {
			category.display();
		}
	}

	private static void add() {
		System.out.println("\n \t \t THÊM MỚI MÃ SẢN PHẨM");
		System.out.println(" \t Nhập tên mã sản phẩm mới:");
		String name = sc.nextLine();

		// kiểm tra tên xem có đang để trống hay không
		if (name == null || name.length() <= 0) {
			System.out.println("\t Tên mã sản phẩm không được để trống: ");
			return;
		}

		// Kiểm tra xem mã sản phẩm có trùng nhau không
		int index = findCategoryByName(name);
		if (index != -1) {
			System.out.println("\t Tên mã sản phẩm đã tồn tại, nhập lại:");
		}

		// tạo 1 đối tượng mới từ category
		Category category = new Category();
		String code = "" + (100 + autoId);
		category.setId(autoId++);
		category.setCode(code);
		category.setName(name);
		categories.add(category);
		System.out.println(" \t Thêm mới mã sản phẩm thành công: ");

	}

	private static void edit() {
		System.out.println("\n \t \t SỬA THÔNG TIN MÃ SẢN PHẨM");

		System.out.println("\t \t Nhập mã sản phẩm cần sửa:");
		String code = sc.nextLine();

		// Tìm xem mã sản phẩm có hay chưa
		int index1 = findCategoryByCode(code);
		if (index1 == -1) {
			System.out.println("\t Mã sản phẩm không có trong danh sách:");
		}

		// Tìm xem mã sp có không:
		System.out.println("\t Nhập tên mã sản phẩm mới:");
		String name = sc.nextLine();

		// Kiểm tra tên không được để trống
		if (name == null || name.length() <= 0) {
			System.out.println("\t Tên mã sp không được để trống:");
			return;
		}

		// Kiểm tra tên mã không được trùng nhau
		int index = findCategoryByName(name);
		if (index != -1) {
			System.out.println(" \t Tên mã sản phẩm đã tồn tại, nhập tên sản phẩm mới:");
			return;
		}

		// Thay tên cũ bằng tên mới
		categories.get(index1).setName(name);
		System.out.println("\t Sửa tên mã sản phẩm thành công:");

	}

	// XÓA MÃ SẢN PHẨM
	private static void remove() {
		System.out.println("\n \t \t XÓA MÃ SẢN PHẨM: ");

		System.out.println("\t Nhập mã sản phẩm cần xóa:");
		String code = sc.nextLine();

		// 1: Tìm xem mã sp có trong danh sách không:
		int index = findCategoryByCode(code);
		if (index == -1) {
			System.out.println("\t mã sản phẩm không có trong danh sách cửa hàng:");
		}

		categories.remove(index);
		System.out.println("\t Đã xóa sản phẩm thành công:");

	}

	private static void sort() {
		Collections.sort(categories, new Comparator<Category>() {
			Collator collator = Collator.getInstance(new Locale("vi", "VN"));

			@Override
			public int compare(Category o1, Category o2) {
				return o1.getName().compareToIgnoreCase(o2.getName());
			}

		});
		System.out.println("\t Đã sắp xếp lại mã sản phẩm: ");

	}

	public static void main(String[] args) {

	}

	// tìm nhà cung cấp theo tên
	public static int findCategoryByName(String name) {
		for (int index = 0; index < categories.size(); index++) {
			if (categories.get(index).getName().trim().equalsIgnoreCase(name.trim())) {
				return index;
			}
		}
		return -1;
	}

	// Tìm chủng loại theo mã code
	public static int findCategoryByCode(String code) {
		for (int index = 0; index < categories.size(); index++) {
			if (categories.get(index).getCode().trim().equalsIgnoreCase(code.trim())) {
				return index;
			}
		}
		return -1;
	}

//	Lấy tên theo ID:
	public static String getNameById(int id) {
		for (Category category : categories) {
			if (category.getId() == id) {
				return category.getName();
			}
		}
		return null;
	}
	
	public static int getCategoryIdByCode(String code) {
		for ( Category category : categories) {
			if ( category.getCode().equalsIgnoreCase(code)) {
				return category.getId();
			}
		}
		return -1;
	}

}
