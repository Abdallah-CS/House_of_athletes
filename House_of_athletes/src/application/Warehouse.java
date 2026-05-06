package application;

public class Warehouse {// define a warehouse class.

	private String warehouse_ID;
	private String warehouse_name;
	private String warehouse_location;

	public Warehouse(String warehouse_ID, String warehouse_name, String warehouse_location) {// define a warehouse constructer with all data.
		this.warehouse_ID = warehouse_ID;
		this.warehouse_name = warehouse_name;
		this.warehouse_location = warehouse_location;
	}

	public Warehouse(String warehouse_name, String warehouse_location) {// define a constructer with out id.
		this.warehouse_ID = null;
		this.warehouse_name = warehouse_name;
		this.warehouse_location = warehouse_location;
	}

	public String getWarehouse_ID() {// define a getter.
		return warehouse_ID;
	}

	public void setWarehouse_ID(String warehouse_ID) {// define a setter.
		this.warehouse_ID = warehouse_ID;
	}

	public String getWarehouse_name() {// define a getter.
		return warehouse_name;
	}

	public void setWarehouse_name(String warehouse_name) {// define a setter.
		this.warehouse_name = warehouse_name;
	}

	public String getWarehouse_location() {// define a getter.
		return warehouse_location;
	}

	public void setWarehouse_location(String warehouse_location) {// define a setter.
		this.warehouse_location = warehouse_location;
	}

	@Override
	public String toString() {// define a to string.
		return "Warehouse [warehouse_ID=" + warehouse_ID + ", warehouse_name=" + warehouse_name + "]";
	}
}