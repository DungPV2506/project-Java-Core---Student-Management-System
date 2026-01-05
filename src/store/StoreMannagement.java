package store;

import java.util.Scanner;

import store.admin.AdminManagement;
import store.admin.category.CategoryManagement;
import store.admin.customer.CustomerManagement;
import store.admin.invoice.InvoiceManagement;
import store.admin.order.OrderManagement;
import store.admin.product.ProductManagement;
import store.users.CartManagement;

public class StoreMannagement {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		CategoryManagement.init();
		ProductManagement.init();
		CustomerManagement.init();
		do {
			System.out.println("\n \t \t CHƯƠNG TRÌNH QUẢN LÝ SHOP THỜI TRNAG:");
			System.out.println("Chon 1 chức năng cần thực hiện :");
			System.out.println("\t1. Cập nhật thông tin hệ thống:");
			System.out.println("\t2. Quản lý bán hàng:");
			System.out.println("\t3. Quản lý đơn hàng:");
			System.out.println("\t0. Quay laị");

			System.out.print("Sự lựa chọn của bạn là:");
			int chon = Integer.parseInt(sc.nextLine());

			switch (chon) {
			case 1:
				AdminManagement.execute();
				break;
			case 2:
				CartManagement.execute();
				break;
			case 3:
				InvoiceManagement.execute();
				break;
			case 0:
				return;
			default:
				System.err.println("Lựa chọn của bạn không hợp lệ, chọn lại");
			}
		} while (true);
	}
}

// VIDEO 1:54:23
//cODE: MỚI LÀM ĐẾN XÓA SẢN PHẨM TRONG CARTMANAGEMENT
