package application;

public class Order {// define a order class.

	private String Order_ID;
	private String Order_date;
	private String total_price;
	private String Customer_ID;
	private String Employee_ID;

	public Order(String order_ID, String order_date, String total_price, String customer_ID, String employee_ID) {// define a constructer order with all data.
		super();
		this.Order_ID = order_ID;
		this.Order_date = order_date;
		this.total_price = total_price;
		this.Customer_ID = customer_ID;
		this.Employee_ID = employee_ID;
	}

	public Order(String order_date, String total_price, String customer_ID, String employee_ID) {// define a contrsucter with out the ID.
		super();
		this.Order_ID = null;
		this.Order_date = order_date;
		this.total_price = total_price;
		this.Customer_ID = customer_ID;
		this.Employee_ID = employee_ID;
	}

	public String getOrder_ID() {// define a getter.
		return Order_ID;
	}

	public void setOrder_ID(String order_ID) {// define a setter.
		Order_ID = order_ID;
	}

	public String getOrder_date() {// define a getter.
		return Order_date;
	}

	public void setOrder_date(String order_date) {// define a setter.
		Order_date = order_date;
	}

	public String getTotal_price() {// define a getter.
		return total_price;
	}

	public void setTotal_price(String total_price) {// define a setter.
		this.total_price = total_price;
	}

	public String getCustomer_ID() {// define a getter.
		return Customer_ID;
	}

	public void setCustomer_ID(String customer_ID) {// define a setter.
		Customer_ID = customer_ID;
	}

	public String getEmployee_ID() {// define a getter.
		return Employee_ID;
	}

	public void setEmployee_ID(String employee_ID) {// define a setter.
		Employee_ID = employee_ID;
	}

	@Override
	public String toString() {// define a to String
		return "Order [Order_ID=" + Order_ID + ", Order_date=" + Order_date + ", total_price=" + total_price
				+ ", Customer_ID=" + Customer_ID + ", Employee_ID=" + Employee_ID + "]";
	}

}
