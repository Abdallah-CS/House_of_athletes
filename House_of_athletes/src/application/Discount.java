package application;

public class Discount {// define a discount class.

	private String discount_id;
	private String discount_type;
	private String discount_value;
	private String product_id;

	public Discount(String discount_id, String discount_type, String discount_value, String product_id) {// define a constructer with all data. 
		super();
		this.discount_id = discount_id;
		this.discount_type = discount_type;
		this.discount_value = discount_value;
		this.product_id = product_id;
	}

	public Discount(String discount_type, String discount_value, String product_id) {// define a constructer with out the id. 
		super();
		this.discount_id = null;
		this.discount_type = discount_type;
		this.discount_value = discount_value;
		this.product_id = product_id;
	}

	public String getDiscount_id() {// define a getter.
		return discount_id;
	}

	public void setDiscount_id(String discount_id) {// define a setter.
		this.discount_id = discount_id;
	}

	public String getDiscount_type() {// define a getter.
		return discount_type;
	}

	public void setDiscount_type(String discount_type) {// define a setter.
		this.discount_type = discount_type;
	}

	public String getDiscount_value() {// define a getter.
		return discount_value;
	}

	public void setDiscount_value(String discount_value) {// define a setter.
		this.discount_value = discount_value;
	}

	public String getProduct_id() {// define a getter.
		return product_id;
	}

	public void setProduct_id(String product_id) {// define a setter.
		this.product_id = product_id;
	}

	@Override
	public String toString() {// define a a to String.
		return "Discount [discount_id=" + discount_id + ", discount_type=" + discount_type + ", discount_value="
				+ discount_value + ", product_id=" + product_id + "]";
	}

}
