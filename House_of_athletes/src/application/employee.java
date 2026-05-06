package application;

public class employee {// define a employee class.

	private String emp_ID;
	private String salary;
	private String Name;
	private String postion;

	public employee(String emp_ID, String name, String salary, String postion) {// define a employee constructer with all data.
		super();
		this.emp_ID = emp_ID;
		this.salary = salary;
		this.Name = name;
		this.postion = postion;
	}

	public employee(String salary, String name, String postion) {// define a constructer with out the ID.
		super();
		this.emp_ID = null;
		this.salary = salary;
		this.Name = name;
		this.postion = postion;
	}

	public String getEmp_ID() {// define a getter.
		return emp_ID;
	}

	public void setEmp_ID(String emp_ID) {// define a setter.
		this.emp_ID = emp_ID;
	}

	public String getSalary() {// define a getter.
		return salary;
	}

	public void setSalary(String salary) {// define a setter.
		this.salary = salary;
	}

	public String getName() {// define a getter.
		return Name;
	}

	public void setName(String name) {// define a setter.
		Name = name;
	}

	public String getPostion() {// define a getter.
		return postion;
	}

	public void setPostion(String postion) {// define a setter.
		this.postion = postion;
	}

	@Override
	public String toString() {// define a to string.
		return "employee [emp_ID=" + emp_ID + ", salary=" + salary + ", Name=" + Name + ", postion=" + postion + "]";
	}

}
