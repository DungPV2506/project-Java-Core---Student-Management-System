package store.admin.invoice;

import java.util.Scanner;

import store.admin.order.OrderManagement;

public class InvoiceManagement {
	static Scanner sc = new Scanner(System.in);

	public static int autoId = 1;

	public static void execute() {

		Invoice invoice = new Invoice();

		do {
			System.out.println("\n \t \t QUẢN LÝ GIỎ HÀNG CỦA BẠN:");
			System.out.println("Chon 1 chức năng cần thực hiện:");
			System.out.println("\t1. Hiển thị danh sách các hóa đơn:");
			System.out.println("\t2. Xóa đơn hàng:");
			System.out.println("\t3. Hiển thị tổng doanh thu có được từ tất cả các hóa đơn:");
			System.out.println("\t4. Hiển thị tổng số tiền thu được theo khách hàng:");
			System.out.println("\t5. Hiển thị tổng số tiền thu được theo sản phẩm đã bán:");
			System.out.println("\t0. Quay lại");

			System.out.print("Lua chon cua ban:");
			int chon = Integer.parseInt(sc.nextLine());

			switch (chon) {
			case 1:
				OrderManagement.display();
				break;
			case 2:
				System.out.println("Nhập mã hóa đơn cần xóa: ");
				int deletdId = Integer.parseInt(sc.nextLine());
				if (OrderManagement.deleteOrderbyId(deletdId)) {
					System.out.println("Đã xóa hóa đơn có mã: " + deletdId);
				} else {
					System.out.println("Không tìm thấy hóa đơn:");
				}

				break;
			case 3:
				double totalRevenue = OrderManagement.getTotal();
				System.out.println("Tổng doanh thu: " + totalRevenue + " VNĐ ");
				break;
			case 4:
				System.out.println("Nhập tên hoặc số điện thoại khách hàng:");
				String key = sc.nextLine();
				double totalCustomer = OrderManagement.getRevenueByCustomer(key);
				System.out.println("Tổng tiền thu được từ khách hàng: " + key + totalCustomer);
				break;
			case 5:

				break;
			case 0:
				return;
			default:
				System.err.println("Lua chon khong hop le, chọn lại");
			}
		} while (true);
	}
}
