package application;

public class Category {

	private String Categoy_ID;
	private String Category_name;
	private String Category_description;

	public Category(String categoy_ID, String category_name, String category_description) {
		super();
		this.Categoy_ID = categoy_ID;
		this.Category_name = category_name;
		this.Category_description = category_description;
	}

	public Category(String category_name, String category_description) {
		super();
		this.Categoy_ID = null;
		this.Category_name = category_name;
		this.Category_description = category_description;
	}

	public String getCategoy_ID() {
		return Categoy_ID;
	}

	public void setCategoy_ID(String categoy_ID) {
		Categoy_ID = categoy_ID;
	}

	public String getCategory_name() {
		return Category_name;
	}

	public void setCategory_name(String category_name) {
		Category_name = category_name;
	}

	public String getCategory_description() {
		return Category_description;
	}

	public void setCategory_description(String category_description) {
		Category_description = category_description;
	}

	@Override
	public String toString() {
		return "Category [Categoy_ID=" + Categoy_ID + ", Category_name=" + Category_name + ", Category_description="
				+ Category_description + "]";
	}

}
