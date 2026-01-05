package store.admin;

import java.util.Scanner;

import store.admin.category.Category;
import store.admin.category.CategoryManagement;
import store.admin.customer.CustomerManagement;
import store.admin.order.OrderManagement;
import store.admin.product.ProductManagement;

public class AdminManagement {
	static Scanner sc = new Scanner(System.in);

	public static void execute() {

		do {
			System.out.println("\n \t \t CẬP NHẬT THÔNG TIN HỆ THÔNG:");
			System.out.println(" Chọn 1 chức năng cần thực hiện: ");
			System.out.println("\t1.  Cập nhật thông tin mã chủng loại :");
			System.out.println("\t2.  Cập nhật thông tin sản phẩm: ");
			System.out.println("\t3.  Cập nhật thông tin khách hàng: ");
			System.out.println("\t4.  Hiển thị danh sách giỏ hàng: ");
			System.out.println("\t0.  Quay lại:");

			System.out.print("Lựa chọn của bạn là:");
			int chon = Integer.parseInt(sc.nextLine());

			switch (chon) {
			case 1:
				CategoryManagement.excute();
				break;
			case 2:
				ProductManagement.execute();
				break;
			case 3:
				CustomerManagement.execute();
				break;
			case 4:
				OrderManagement.display();
				break;
			case 0:
				return;
			default:
				System.err.println("Lua chon khong hop le, chọn lại");
			}
		} while (true);
	}

	public static void main(String[] args) {

	}

}
