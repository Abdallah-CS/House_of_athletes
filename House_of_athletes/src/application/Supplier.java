package application;

public class Supplier {// define a supplier class.

	private String Supplier_ID;
	private String Supplier_name;
	private String Supplier_phone;
	private String Supplier_address;

	public Supplier(String supplier_ID, String supplier_name, String supplier_phone, String supplier_address) {// define a supplier with all data. 
		super();
		this.Supplier_ID = supplier_ID;
		this.Supplier_name = supplier_name;
		this.Supplier_phone = supplier_phone;
		this.Supplier_address = supplier_address;
	}

	public Supplier(String supplier_name, String supplier_phone, String supplier_address) {// define a cosntructer with out id.
		super();
		this.Supplier_ID = null;
		this.Supplier_name = supplier_name;
		this.Supplier_phone = supplier_phone;
		this.Supplier_address = supplier_address;
	}

	public String getSupplier_ID() {// define a getter.
		return Supplier_ID;
	}

	public void setSupplier_ID(String supplier_ID) {// define a setter.
		Supplier_ID = supplier_ID;
	}

	public String getSupplier_name() {// define a getter.
		return Supplier_name;
	}

	public void setSupplier_name(String supplier_name) {// define a setter.
		Supplier_name = supplier_name;
	}

	public String getSupplier_phone() {// define a getter.
		return Supplier_phone;
	}

	public void setSupplier_phone(String supplier_phone) {// define a setter.
		Supplier_phone = supplier_phone;
	}

	public String getSupplier_address() {// define a getter.
		return Supplier_address;
	}

	public void setSupplier_address(String supplier_address) {// define a setter.
		Supplier_address = supplier_address;
	}

	@Override
	public String toString() {// define a to String.
		return "Supplier [Supplier_ID=" + Supplier_ID + ", Supplier_name=" + Supplier_name + ", Supplier_phone="
				+ Supplier_phone + ", Supplier_address=" + Supplier_address + "]";
	}

}
