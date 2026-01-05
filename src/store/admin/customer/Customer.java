package store.admin.customer;

public class Customer {
	private int id1;
	private String code;
	private String phone;
	private String name1;

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public Customer(String phone) {
		super();
		this.phone = phone;
	}

	public void display() {
		System.out.printf("%3d %10s %-30s %n", this.id1, this.code, this.name1);
	}

	public Customer() {
		super();
	}

	public int getId1() {
		return id1;
	}

	public void setId1(int id1) {
		this.id1 = id1;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getName1() {
		return name1;
	}

	public void setName1(String name1) {
		this.name1 = name1;
	}

	public Customer(int id1, String code, String name1, String phone) {
		super();
		this.id1 = id1;
		this.code = code;
		this.name1 = name1;
		this.phone = phone;
	}
}
