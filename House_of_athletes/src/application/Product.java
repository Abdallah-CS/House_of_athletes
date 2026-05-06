package application;

public class Product {// define a product class.

	private String Product_ID;
	private String Product_price;
	private String Category_ID;
	private String Product_name;
	private String Product_quantity;

	public Product(String product_ID, String product_price, String category_ID, String product_name,
			String product_quantity) {// define a product constructer with all data.
		super();
		this.Product_ID = product_ID;
		this.Product_price = product_price;
		this.Category_ID = category_ID;
		this.Product_name = product_name;
		this.Product_quantity = product_quantity;
	}

	public Product(String product_price, String category_ID, String product_name, String product_quantity) {// define a product constructer with out the id.  
		super();
		this.Product_ID = null;
		this.Product_price = product_price;
		this.Category_ID = category_ID;
		this.Product_name = product_name;
		this.Product_quantity = product_quantity;
	}

	public String getProduct_ID() {// define a getter.
		return Product_ID;
	}

	public void setProduct_ID(String product_ID) {// define a setter.
		Product_ID = product_ID;
	}

	public String getProduct_name() {// define a getter.
		return Product_name;
	}

	public void setProduct_name(String product_name) {// define a setter.
		Product_name = product_name;
	}

	public String getProduct_price() {// define a getter.
		return Product_price;
	}

	public void setProduct_price(String product_price) {// define a setter.
		Product_price = product_price;
	}

	public String getProduct_quantity() {// define a getter.
		return Product_quantity;
	}

	public void setProduct_quantity(String product_quantity) {// define a setter.
		Product_quantity = product_quantity;
	}

	public String getCategory_ID() {// define a getter.
		return Category_ID;
	}

	public void setCategory_ID(String category_ID) {// define a setter.
		Category_ID = category_ID;
	}

	@Override
	public String toString() {// define a to String.
		return "Product [Product_ID=" + Product_ID + ", Product_name=" + Product_name + ", Product_quantity="
				+ Product_quantity + ", Product_price=" + Product_price + ", Category_ID=" + Category_ID + "]";
	}

}
