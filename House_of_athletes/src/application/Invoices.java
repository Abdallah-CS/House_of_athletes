package application;

public class Invoices {// define a invoices class.

	private String Invoices_ID;
	private String Invoices_Date;
	private String Invoices_Total_Amount;
	private String Order_ID;

	public Invoices(String invoices_ID, String invoices_Date, String invoices_Total_Amount, String order_ID) {// define a invoices constructer.
		super();
		this.Invoices_ID = invoices_ID;
		this.Invoices_Date = invoices_Date;
		this.Invoices_Total_Amount = invoices_Total_Amount;
		this.Order_ID = order_ID;
	}

	public Invoices(String invoices_Date, String invoices_Total_Amount, String order_ID) {// define a invoices class with out the ID.
		super();
		this.Invoices_ID = null;
		this.Invoices_Date = invoices_Date;
		this.Invoices_Total_Amount = invoices_Total_Amount;
		this.Order_ID = order_ID;
	}

	public String getInvoices_ID() {// define a getter.
		return Invoices_ID;
	}

	public void setInvoices_ID(String invoices_ID) {// define a setter.
		Invoices_ID = invoices_ID;
	}

	public String getOrder_ID() {// define a getter.
		return Order_ID;
	}

	public void setOrder_ID(String order_ID) {// define a setter.
		Order_ID = order_ID;
	}

	public String getInvoices_Date() {// define a getter.
		return Invoices_Date;
	}

	public void setInvoices_Date(String invoices_Date) {// define a setter.
		Invoices_Date = invoices_Date;
	}

	public String getInvoices_Total_Amount() {// define a getter.
		return Invoices_Total_Amount;
	}

	public void setInvoices_Total_Amount(String invoices_Total_Amount) {// define a setter.
		Invoices_Total_Amount = invoices_Total_Amount;
	}

	@Override
	public String toString() {// define a to String.
		return "Invoice " + Invoices_ID;
	}
}
