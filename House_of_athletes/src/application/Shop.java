package application;

public class Shop {// define a shop class.

	private String Shop_ID;
	private String Shop_name;
	private String Shop_address;
	private String employee_ID;
	private String supplier_ID;

	public Shop(String shop_ID, String shop_name, String shop_address, String employee_ID, String supplier_ID) {// define a shop constucter with all data.
		super();
		this.Shop_ID = shop_ID;
		this.Shop_name = shop_name;
		this.Shop_address = shop_address;
		this.employee_ID = employee_ID;
		this.supplier_ID = supplier_ID;
	}

	public Shop(String shop_name, String shop_address, String employee_ID, String supplier_ID) {// define a constructer with out data.
		super();
		this.Shop_ID = null;
		this.Shop_name = shop_name;
		this.Shop_address = shop_address;
		this.employee_ID = employee_ID;
		this.supplier_ID = supplier_ID;
	}

	public String getShop_ID() {// define a getter.
		return Shop_ID;
	}

	public void setShop_ID(String shop_ID) {// define a setter.
		Shop_ID = shop_ID;
	}

	public String getShop_name() {// define a getter.
		return Shop_name;
	}

	public void setShop_name(String shop_name) {// define a setter.
		Shop_name = shop_name;
	}

	public String getShop_address() {// define a getter.
		return Shop_address;
	}

	public void setShop_address(String shop_address) {// define a setter.
		Shop_address = shop_address;
	}

	public String getEmployee_ID() {// define a getter.
		return employee_ID;
	}

	public void setEmployee_ID(String employee_ID) {// define a setter.
		this.employee_ID = employee_ID;
	}

	public String getSupplier_ID() {// define a getter.

		return supplier_ID;
	}

	public void setSupplier_ID(String supplier_ID) {// define a setter.
		this.supplier_ID = supplier_ID;
	}

	@Override
	public String toString() {// define a to String.
		return Shop_name;
	}

}
