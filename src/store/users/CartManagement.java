package store.users;

import java.util.Scanner;

import store.admin.order.Order;
import store.admin.order.OrderManagement;
import store.admin.product.ProductManagement;

public class CartManagement {
	static Scanner sc = new Scanner(System.in);

	public static int autoId = 1;

	public static void execute() {

		Cart cart = new Cart();

		do {
			System.out.println("\n \t \t QUẢN LÝ GIỎ HÀNG CỦA BẠN:");
			System.out.println("Chon 1 chức năng cần thực hiện:");
			System.out.println("\t1. Xem danh sách sản phẩm:");
			System.out.println("\t2. Xem giỏ hàng:");
			System.out.println("\t3. Thêm sản phẩm vào giỏ hàng");
			System.out.println("\t4. Sửa thông tin hàng trong giỏ:");
			System.out.println("\t5. Xóa sản phẩm trong giỏ hàng:");
			System.out.println("\t6. Đặt hàng/Thanh toán:");
			System.out.println("\t0. Quay lại");

			System.out.print("Lựa chọn của bạn:");
			int chon = Integer.parseInt(sc.nextLine());

			switch (chon) {
			case 1:
				ProductManagement.display();
				break;
			case 2:
				cart.display();
				break;
			case 3:
				cart.add();
				break;
			case 4:
				cart.edit();
				break;
			case 5:
				cart.remove();
				break;
			case 6:
				cart.checkout();
				System.out.println("Bạn đã đặt hàng thành công:");

				cart = new Cart(); // reset giỏ hàng
				break;
			case 0:
				return;
			default:
				System.err.println("Lựa chọn không hợp lệ, vui lòng chọn lại");
			}
		} while (true);
	}
}
