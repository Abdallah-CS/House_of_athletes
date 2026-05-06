package application;

public class Customer {// define a customer class for dealing with customer.

	private String Customer_ID;// define a a customer id.
	private String Customer_name;// define a a customer name.
	private String Customer_address;// define a a customer address.
	private String Customer_phone;// define a a customer phone.
	private String Customer_email;// define a a customer email.

	public Customer(String customer_ID, String customer_name, String customer_address, String customer_phone,
			String customer_email) {// define a customer constructer with all data.

		this.Customer_ID = customer_ID;
		this.Customer_name = customer_name;
		this.Customer_address = customer_address;
		this.Customer_phone = customer_phone;
		this.Customer_email = customer_email;
	}

	public Customer(String customer_name, String customer_address, String customer_phone, String customer_email) {// define a customer constrocter with out the id. 

		this.Customer_ID = null;
		this.Customer_name = customer_name;
		this.Customer_address = customer_address;
		this.Customer_phone = customer_phone;
		this.Customer_email = customer_email;
	}

	public String getCustomer_ID() {// define a getter.
		return Customer_ID;
	}

	public void setCustomer_ID(String customer_ID) {
		Customer_ID = customer_ID;
	}

	public String getCustomer_name() {// define a getter.
		return Customer_name;
	}

	public void setCustomer_name(String customer_name) {// define a setter.
		Customer_name = customer_name;
	}

	public String getCustomer_address() {// define a getter.
		return Customer_address;
	}

	public void setCustomer_address(String customer_address) {// define a setter.
		Customer_address = customer_address;
	}

	public String getCustomer_phone() {// define a getter.
		return Customer_phone;
	}

	public void setCustomer_phone(String customer_phone) {// define a setter.
		Customer_phone = customer_phone;
	}

	public String getCustomer_email() {// define a getter.
		return Customer_email;
	}

	public void setCustomer_email(String customer_email) {// define a setter.
		Customer_email = customer_email;
	}

	@Override
	public String toString() {// define a to string. 
		return "Customer [Customer_ID=" + Customer_ID + ", Customer_name=" + Customer_name + ", Customer_address="
				+ Customer_address + ", Customer_phone=" + Customer_phone + ", Customer_email=" + Customer_email + "]";
	}

}
