package application;

public class Return {// define a return class.

	private String return_id;
	private String Order_id;
	private String return_reason;

	public Return(String return_id, String order_id, String return_reason) {// define a return constructer with all data.
		super();
		this.return_id = return_id;
		this.Order_id = order_id;
		this.return_reason = return_reason;
	}

	public Return(String order_id, String return_reason) {// define a return constructer with out data.
		super();
		this.return_id = null;
		this.Order_id = order_id;
		this.return_reason = return_reason;
	}

	public String getReturn_id() {// define a getter.
		return return_id;
	}

	public void setReturn_id(String return_id) {// define a setter.
		this.return_id = return_id;
	}

	public String getOrder_id() {// define a getter.
		return Order_id;
	}

	public void setOrder_id(String order_id) {// define a setter.
		Order_id = order_id;
	}

	public void setReturn_reason(String return_reason) {// define a setter.
		this.return_reason = return_reason;
	}

	public String getReturn_reason() {// define a getter.
		return return_reason;
	}

	@Override
	public String toString() {// define a to String.
		return "Return " + return_id;
	}

}
