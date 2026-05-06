package application;

public class Stock {// define a stock class.

	private String warehouse_id;
	private String product_id;
	private String quantity;
	private String last_update;

	public Stock(String warehouse_id, String product_id, String quantity, String last_update) {// define a constructer with all data.
		this.warehouse_id = warehouse_id;
		this.product_id = product_id;
		this.quantity = quantity;
		this.last_update = last_update;
	}

	public Stock(String warehouse_id, String product_id, String quantity) {// define a constructer with out the last update.
		this(warehouse_id, product_id, quantity, null);
	}

	public String getWarehouse_id() {// define a getter.

		return warehouse_id;
	}

	public void setWarehouse_id(String warehouse_id) {// define a setter.

		this.warehouse_id = warehouse_id;
	}

	public String getProduct_id() {// define a getter.
		return product_id;
	}

	public void setProduct_id(String product_id) {// define a setter.
		this.product_id = product_id;
	}

	public String getQuantity() {// define a getter.
		return quantity;
	}

	public void setQuantity(String quantity) {// define a setter.
		this.quantity = quantity;
	}

	public String getLast_update() {// define a getter.
		return last_update;
	}

	public void setLast_update(String last_update) {// define a setter.
		this.last_update = last_update;
	}

	@Override
	public String toString() {// define a to String.
		return "Stock [warehouse_id=" + warehouse_id + ", product_id=" + product_id + "]";
	}
}