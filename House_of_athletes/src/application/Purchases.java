package application;

public class Purchases {// define a class type purchases.

	private String Purchases_ID;
	private String Supplier_ID;
	private String Product_ID;
	private String Quantity;
	private String Date;

	public Purchases(String purchases_ID, String supplier_ID, String product_ID, String quantity, String date) {// define a constructer with all data.
		super();
		this.Purchases_ID = purchases_ID;
		this.Supplier_ID = supplier_ID;
		this.Product_ID = product_ID;
		this.Quantity = quantity;
		this.Date = date;
	}

	public Purchases(String supplier_ID, String product_ID, String quantity, String date) {// define a constructer with out ID.
		super();
		this.Purchases_ID = null;
		this.Supplier_ID = supplier_ID;
		this.Product_ID = product_ID;
		this.Quantity = quantity;
		this.Date = date;
	}

	public String getPurchases_ID() {// define a getter.
		return Purchases_ID;
	}

	public void setPurchases_ID(String purchases_ID) {// define a setter.
		Purchases_ID = purchases_ID;
	}

	public String getQuantity() {// define a getter.
		return Quantity;
	}

	public void setQuantity(String quantity) {// define a setter.
		Quantity = quantity;
	}

	public String getDate() {// define a getter.
		return Date;
	}

	public void setDate(String date) {// define a setter.
		Date = date;
	}

	public String getSupplier_ID() {// define a getter.
		return Supplier_ID;
	}

	public void setSupplier_ID(String supplier_ID) {// define a setter.
		Supplier_ID = supplier_ID;
	}

	public String getProduct_ID() {// define a getter.
		return Product_ID;
	}

	public void setProduct_ID(String product_ID) {// define a setter.
		Product_ID = product_ID;
	}

	@Override
	public String toString() {// define a to String.
		return "Purchase " + Purchases_ID;
	}

}
