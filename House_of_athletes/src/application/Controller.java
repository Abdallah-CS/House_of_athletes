package application;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.Period;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.Properties;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;

public class Controller {// deinfe a controller class.

	private ArrayList<Customer> cusar = new ArrayList<Customer>();
	private ObservableList<Customer> cusob = FXCollections.observableArrayList();
	private ArrayList<Product> prodar = new ArrayList<Product>();
	private ObservableList<Product> prodob = FXCollections.observableArrayList();
	private ArrayList<Category> catar = new ArrayList<Category>();
	private ObservableList<Category> catob = FXCollections.observableArrayList();
	private ArrayList<Supplier> supar = new ArrayList<Supplier>();
	private ObservableList<Supplier> supob = FXCollections.observableArrayList();
	private ArrayList<employee> empar = new ArrayList<employee>();
	private ObservableList<employee> empob = FXCollections.observableArrayList();
	private ArrayList<Order> ordar = new ArrayList<Order>();
	private ObservableList<Order> ordob = FXCollections.observableArrayList();
	private ObservableList<Warehouse> warhob = FXCollections.observableArrayList();
	private ArrayList<Discount> disar = new ArrayList<Discount>();
	private ObservableList<Discount> disob = FXCollections.observableArrayList();
	private ArrayList<Purchases> purar = new ArrayList<Purchases>();
	private ObservableList<Purchases> purob = FXCollections.observableArrayList();
	private ArrayList<Return> retar = new ArrayList<Return>();
	private ObservableList<Return> retob = FXCollections.observableArrayList();
	private String dbURL;
	private static String dbUsername = "root";
	private static String dbPassword = "12345";
	private static String URL = "127.0.0.1";
	private static String port = "3306";
	private static String dbName = "House_of_athletes";
	private static Connection con;
	private ArrayList<Stock> stocar = new ArrayList<>();
	private ObservableList<Stock> stocob = FXCollections.observableArrayList();
	Stock stock;
	TableView<Stock> sto;
	Customer cust;
	Product product;
	Category Category;
	employee employee;
	Invoices invoices;
	Order order;
	Shop shop;
	Discount discount;
	Warehouse warh;
	Purchases purh;
	Return retu;

	@FXML
	private Button Statistics_but;

	@FXML
	private Button add_but;

	@FXML
	private Button sear_but;

	@FXML
	private Label address_label;

	@FXML
	private TextField address_text;

	@FXML
	private Button cat_but;

	@FXML
	private Button cus_but;

	@FXML
	private Button del_but;

	@FXML
	private Button dis_but;

	@FXML
	private Label email_label;

	@FXML
	private TextField email_text;

	@FXML
	private Button emp_but;

	@FXML
	private Label entity_name;

	@FXML
	private Label id_label;

	@FXML
	private TextField id_text;

	@FXML
	private Button invo_but;

	@FXML
	private Label name_label;

	@FXML
	private TextField name_text;

	@FXML
	private Button order_but;

	@FXML
	private Label phone_label;

	@FXML
	private TextField phone_text;

	@FXML
	private Button prod_but;

	@FXML
	private Button purc_but;

	@FXML
	private Button ret_but;

	@FXML
	private TextField search_fa;

	@FXML
	private Button supp_but;

	@FXML
	private TableView<?> table;

	@FXML
	private Button upd_but;

	@FXML
	private Button ware_but;

	@FXML
	private Label price_label;

	@FXML
	private TextField price_text;

	@FXML
	private Button shop_but;
	@FXML
	private LineChart<String, Number> salesLineChart;
	@FXML
	private PieChart categoryPieChart;

	@FXML
	public void initialize() {// define a intialize fundtion for charts.
		loadDashboardCharts();// call the load charts function.
		loadTotalRevenue();// call total revenue function.
		loadNewCustomers();// call new customer function.
		loadTopProduct();// call the load top product.
		if (salesLineChart != null) {
			salesLineChart.setLegendSide(javafx.geometry.Side.BOTTOM);
			salesLineChart.setCreateSymbols(true);
			salesLineChart.setAnimated(false);
		}
		if (categoryPieChart != null) {
			categoryPieChart.setLegendSide(javafx.geometry.Side.BOTTOM);
		}
	}

	@FXML
	private Label totalRevenueLabel;
	@FXML
	private Label newCustomersLabel;
	@FXML
	private Label topProductLabel;
	TableView<Customer> cus;

	TableView<Product> prod;

	TableView<Category> cat;

	TableView<Supplier> sup;

	TableView<employee> emp;

	TableView<Invoices> inv;

	TableView<Order> or;

	TableView<Shop> sho;

	TableView<Discount> dis;

	TableView<Warehouse> war;

	TableView<Purchases> pur;

	TableView<Return> ret;

	@FXML
	private void customer_click() {// define a customer click function.
		id_text.setEditable(false);
		table.getItems().clear();// clear all the data table.
		table.getColumns().clear();// clear the columns table.
		get_old_coust();// get all data from data base.
		entity_name.setText("Customer");// set the entity name for customer.
		table.getColumns().clear();// clear the old columns from the custmoer.
		cus = (TableView<Customer>) table;

		TableColumn<Customer, String> cus_id = new TableColumn<>("Customer ID");// define a customer id column.
		cus_id.setCellValueFactory(new PropertyValueFactory<>("Customer_ID"));

		TableColumn<Customer, String> cus_name = new TableColumn<>("Customer Name");// define a customer name column.
		cus_name.setCellValueFactory(new PropertyValueFactory<>("Customer_name"));

		TableColumn<Customer, String> cus_address = new TableColumn<>("Customer Address");// define a customer address column.
		cus_address.setCellValueFactory(new PropertyValueFactory<>("Customer_address"));

		TableColumn<Customer, String> cus_phone = new TableColumn<>("Customer Phone");// define a customer phone column.
		cus_phone.setCellValueFactory(new PropertyValueFactory<>("Customer_phone"));

		TableColumn<Customer, String> cus_email = new TableColumn<>("Customer Email");// define a customer email column.
		cus_email.setCellValueFactory(new PropertyValueFactory<>("Customer_email"));

		cus.getColumns().addAll(cus_id, cus_name, cus_address, cus_phone, cus_email);// add the customer column for the table.

		id_label.setText("Customer ID");// set the id text.
		id_label.setVisible(true);
		id_text.setVisible(true);
		id_text.clear();

		name_label.setText("Customer Name");// set the id name.
		name_label.setVisible(true);
		name_text.setVisible(true);
		name_text.clear();

		address_label.setText("Customer Address");// set the id address.
		address_label.setVisible(true);
		address_text.setVisible(true);
		address_text.clear();

		phone_label.setText("Customer Phone_number");// set the id phone number.
		phone_label.setVisible(true);
		phone_text.setVisible(true);
		phone_text.clear();

		email_label.setText("Customer Email");// set the id email.
		email_label.setVisible(true);
		email_text.setVisible(true);
		email_text.clear();

		price_label.setVisible(false);
		price_text.setVisible(false);

		cus.setItems(cusob);// add it to the list.
		cus.refresh();

	}

	@FXML
	void product_click() {// define a product click.
		table.getItems().clear();
		table.getColumns().clear();
		get_old_prod();
		entity_name.setText("Product");
		table.getColumns().clear();
		prod = (TableView<Product>) table;

		TableColumn<Product, String> prod_id = new TableColumn<>("Product ID");// define a product id.
		prod_id.setCellValueFactory(new PropertyValueFactory<>("Product_ID"));

		TableColumn<Product, String> prod_name = new TableColumn<>("Product Name");// define a product name.
		prod_name.setCellValueFactory(new PropertyValueFactory<>("Product_name"));

		TableColumn<Product, String> prod_price = new TableColumn<>("Product price");// define a product price.
		prod_price.setCellValueFactory(new PropertyValueFactory<>("Product_price"));

		TableColumn<Product, String> prod_quan = new TableColumn<>("Product Quantity");// define a product quantity.
		prod_quan.setCellValueFactory(new PropertyValueFactory<>("Product_quantity"));

		TableColumn<Product, String> cat_id = new TableColumn<>("Category ID");// define a category id.
		cat_id.setCellValueFactory(new PropertyValueFactory<>("Category_ID"));

		prod.getColumns().addAll(prod_id, prod_name, prod_price, prod_quan, cat_id);// add the column table.

		id_label.setText("Product ID");
		id_label.setVisible(true);
		id_text.setVisible(true);
		id_text.clear();

		name_label.setText("Product Name");
		name_label.setVisible(true);
		name_text.setVisible(true);
		name_text.clear();

		address_label.setText("Product price");
		address_label.setVisible(true);
		address_text.setVisible(true);
		address_text.clear();

		phone_label.setText("Product Quantity");
		phone_label.setVisible(true);
		phone_text.setVisible(true);
		phone_text.clear();

		email_label.setText("Category ID");
		email_label.setVisible(true);
		email_text.setVisible(true);
		email_text.clear();

		price_label.setVisible(false);
		price_text.setVisible(false);

		prod.setItems(prodob);// add it to the list.
		prod.refresh();
	}

	@FXML
	void category_click() {// define a category click.
		table.getItems().clear();
		table.getColumns().clear();
		get_old_cat();// get the old data from the database.
		entity_name.setText("Category");
		table.getColumns().clear();
		cat = (TableView<Category>) table;

		TableColumn<Category, String> cat_id = new TableColumn<>("Category ID");// define a category id column.
		cat_id.setCellValueFactory(new PropertyValueFactory<>("Categoy_ID"));

		TableColumn<Category, String> cat_name = new TableColumn<>("Category Name");// define a category name column.
		cat_name.setCellValueFactory(new PropertyValueFactory<>("Category_name"));

		TableColumn<Category, String> cat_des = new TableColumn<>("Category Description");// define a category description column.
		cat_des.setCellValueFactory(new PropertyValueFactory<>("Category_description"));

		cat.getColumns().addAll(cat_id, cat_name, cat_des);// add them to the table.

		id_label.setText("Category ID");
		id_label.setVisible(true);
		id_text.setVisible(true);
		id_text.clear();

		name_label.setText("Category Name");
		name_label.setVisible(true);
		name_text.setVisible(true);
		name_text.clear();

		phone_label.setText("Category Description");
		phone_label.setVisible(true);
		phone_text.setVisible(true);
		phone_text.clear();

		address_label.setVisible(false);
		address_text.setVisible(false);

		email_label.setVisible(false);
		email_text.setVisible(false);

		price_label.setVisible(false);
		price_text.setVisible(false);

		cat.setItems(catob);// add it to the list.
		cat.refresh();

	}

	@FXML
	void supplier_click() {// define a supplier id.
		table.getItems().clear();
		table.getColumns().clear();
		get_old_sup();// get the old data from the data base. 
		entity_name.setText("Supplier");
		table.getColumns().clear();
		sup = (TableView<Supplier>) table;

		TableColumn<Supplier, String> sup_id = new TableColumn<>("Supplier ID");// define a supplier id column.
		sup_id.setCellValueFactory(new PropertyValueFactory<>("Supplier_ID"));

		TableColumn<Supplier, String> sup_name = new TableColumn<>("Supplier Name");// define a supplier name column.
		sup_name.setCellValueFactory(new PropertyValueFactory<>("Supplier_name"));

		TableColumn<Supplier, String> sup_phone = new TableColumn<>("Supplier Phone");// define a supplier phone column.
		sup_phone.setCellValueFactory(new PropertyValueFactory<>("Supplier_phone"));

		TableColumn<Supplier, String> sup_address = new TableColumn<>("Supplier Address");// define a supplier address column.
		sup_address.setCellValueFactory(new PropertyValueFactory<>("Supplier_address"));

		sup.getColumns().addAll(sup_id, sup_name, sup_phone, sup_address);// add the column to the table.

		id_label.setText("Supplier ID");
		id_label.setVisible(true);
		id_text.setVisible(true);
		id_text.clear();

		name_label.setText("Supplier Name");
		name_label.setVisible(true);
		name_text.setVisible(true);
		name_text.clear();

		phone_label.setText("Supplier Phone");
		phone_label.setVisible(true);
		phone_text.setVisible(true);
		phone_text.clear();

		address_label.setText("Supplier Address");
		address_label.setVisible(true);
		address_text.setVisible(true);
		address_text.clear();

		email_label.setVisible(false);
		email_text.setVisible(false);

		price_label.setVisible(false);
		price_text.setVisible(false);

		sup.setItems(supob);// add it to the list.
		sup.refresh();
	}

	@FXML
	void employee_click() {// define a employee click.
		table.getItems().clear();
		table.getColumns().clear();
		get_old_emp();// get the old data from the data base.
		entity_name.setText("Employee");
		table.getColumns().clear();
		emp = (TableView<employee>) table;

		TableColumn<employee, String> emp_id = new TableColumn<>("Employee ID");// define a employee id column.
		emp_id.setCellValueFactory(new PropertyValueFactory<>("emp_ID"));

		TableColumn<employee, String> emp_name = new TableColumn<>("Employee Name");// define a employee name column.
		emp_name.setCellValueFactory(new PropertyValueFactory<>("Name"));

		TableColumn<employee, String> emp_salary = new TableColumn<>("Employee Salary");// define a employee salary column.
		emp_salary.setCellValueFactory(new PropertyValueFactory<>("salary"));

		TableColumn<employee, String> emp_position = new TableColumn<>("Employee Position");// define a employee position column.
		emp_position.setCellValueFactory(new PropertyValueFactory<>("postion"));

		emp.getColumns().addAll(emp_id, emp_name, emp_salary, emp_position);// add the columns to the table.

		id_label.setText("Employee ID");
		id_label.setVisible(true);
		id_text.setVisible(true);
		id_text.clear();

		name_label.setText("Employee Name");
		name_label.setVisible(true);
		name_text.setVisible(true);
		name_text.clear();

		phone_label.setText("Employee Salary");
		phone_label.setVisible(true);
		phone_text.setVisible(true);
		phone_text.clear();

		address_label.setText("Employee Position");
		address_label.setVisible(true);
		address_text.setVisible(true);
		address_text.clear();

		email_label.setVisible(false);
		email_text.setVisible(false);

		price_label.setVisible(false);
		price_text.setVisible(false);

		emp.setItems(empob);// add it to the list.
		emp.refresh();

	}

	@FXML
	void order_click() {// define a 
		table.getItems().clear();
		table.getColumns().clear();
		get_old_ord();
		entity_name.setText("Order");
		table.getColumns().clear();
		or = (TableView<Order>) table;

		TableColumn<Order, String> or_id = new TableColumn<>("Order ID");
		or_id.setCellValueFactory(new PropertyValueFactory<>("Order_ID"));

		TableColumn<Order, String> or_date = new TableColumn<>("Order Date");
		or_date.setCellValueFactory(new PropertyValueFactory<>("Order_date"));

		TableColumn<Order, String> total_price = new TableColumn<>("total_price");
		total_price.setCellValueFactory(new PropertyValueFactory<>("total_price"));

		TableColumn<Order, String> cus_id = new TableColumn<>("Customer ID");
		cus_id.setCellValueFactory(new PropertyValueFactory<>("Customer_ID"));

		TableColumn<Order, String> emp_id = new TableColumn<>("Employee ID");
		emp_id.setCellValueFactory(new PropertyValueFactory<>("Employee_ID"));

		or.getColumns().addAll(or_id, or_date, total_price, cus_id, emp_id);

		id_label.setText("Order ID");
		id_label.setVisible(true);
		id_text.setVisible(true);
		id_text.clear();

		name_label.setText("Order Date");
		name_label.setVisible(true);
		name_text.setVisible(true);
		name_text.clear();

		phone_label.setText("total Price");
		phone_label.setVisible(true);
		phone_text.setVisible(true);
		phone_text.clear();

		address_label.setText("Customer ID");
		address_label.setVisible(true);
		address_text.setVisible(true);
		address_text.clear();

		email_label.setText("Employee ID");
		email_label.setVisible(true);
		email_text.setVisible(true);
		email_text.clear();

		price_label.setVisible(false);
		price_text.setVisible(false);

		or.setItems(ordob);
		or.refresh();
	}

	@FXML
	void warehouse_click() {
		table.getItems().clear();
		table.getColumns().clear();
		get_old_war();
		entity_name.setText("Warehouse");
		table.getColumns().clear();
		war = (TableView<Warehouse>) table;

		TableColumn<Warehouse, String> war_id = new TableColumn<>("Warehouse ID");
		war_id.setCellValueFactory(new PropertyValueFactory<>("Warehouse_ID"));

		TableColumn<Warehouse, String> war_name = new TableColumn<>("Warehouse Name");
		war_name.setCellValueFactory(new PropertyValueFactory<>("Warehouse_name"));

		TableColumn<Warehouse, String> war_location = new TableColumn<>("Warehouse Location");
		war_location.setCellValueFactory(new PropertyValueFactory<>("Warehouse_location"));

		war.getColumns().addAll(war_id, war_name, war_location);

		id_label.setText("Warehouse ID");
		id_label.setVisible(true);
		id_text.setVisible(true);
		id_text.clear();

		name_label.setText("Warehouse Name");
		name_label.setVisible(true);
		name_text.setVisible(true);
		name_text.clear();

		phone_label.setText("Warehouse Location");
		phone_label.setVisible(true);
		phone_text.setVisible(true);
		phone_text.clear();

		address_label.setVisible(false);
		address_text.setVisible(false);

		email_label.setVisible(false);
		email_text.setVisible(false);

		price_label.setVisible(false);
		price_text.setVisible(false);

		war.setItems(warhob);
		war.refresh();
	}

	@FXML
	void stock_click() {
		table.getItems().clear();
		table.getColumns().clear();
		get_old_stock();
		entity_name.setText("Stock");
		table.getColumns().clear();
		sto = (TableView<Stock>) table;

		TableColumn<Stock, String> prod_id = new TableColumn<>("Product ID");
		prod_id.setCellValueFactory(new PropertyValueFactory<>("product_id"));

		TableColumn<Stock, String> war_id = new TableColumn<>("Warehouse ID");
		war_id.setCellValueFactory(new PropertyValueFactory<>("warehouse_id"));

		TableColumn<Stock, String> qty = new TableColumn<>("Quantity");
		qty.setCellValueFactory(new PropertyValueFactory<>("quantity"));

		TableColumn<Stock, String> upd = new TableColumn<>("Last Update");
		upd.setCellValueFactory(new PropertyValueFactory<>("last_update"));

		sto.getColumns().addAll(prod_id, war_id, qty, upd);

		id_label.setText("--");
		id_label.setVisible(false);
		id_text.setVisible(false);
		id_text.clear();

		name_label.setText("Product ID");
		name_label.setVisible(true);
		name_text.setVisible(true);
		name_text.clear();

		phone_label.setText("Warehouse ID");
		phone_label.setVisible(true);
		phone_text.setVisible(true);
		phone_text.clear();

		address_label.setText("Quantity");
		address_label.setVisible(true);
		address_text.setVisible(true);
		address_text.clear();

		email_label.setText("Last Update ");
		email_label.setVisible(true);
		email_text.setVisible(true);
		email_text.clear();

		price_label.setVisible(false);
		price_text.setVisible(false);

		sto.setItems(stocob);
		sto.refresh();
	}

	@FXML
	void purchases_click() {
		table.getItems().clear();
		table.getColumns().clear();
		get_old_pur();
		entity_name.setText("Purchases");
		table.getColumns().clear();
		pur = (TableView<Purchases>) table;

		TableColumn<Purchases, String> pur_id = new TableColumn<>("Purchases ID");
		pur_id.setCellValueFactory(new PropertyValueFactory<>("Purchases_ID"));

		TableColumn<Purchases, String> sup_id = new TableColumn<>("Supplier ID");
		sup_id.setCellValueFactory(new PropertyValueFactory<>("Supplier_ID"));

		TableColumn<Purchases, String> prod_id = new TableColumn<>("Product ID");
		prod_id.setCellValueFactory(new PropertyValueFactory<>("Product_ID"));

		TableColumn<Purchases, String> pur_quan = new TableColumn<>("Quantity");
		pur_quan.setCellValueFactory(new PropertyValueFactory<>("Quantity"));

		TableColumn<Purchases, String> pur_date = new TableColumn<>("Date");
		pur_date.setCellValueFactory(new PropertyValueFactory<>("Date"));

		pur.getColumns().addAll(pur_id, sup_id, prod_id, pur_quan, pur_date);

		id_label.setText("Purchases ID");
		id_label.setVisible(true);
		id_text.setVisible(true);
		id_text.clear();

		name_label.setText("Supplier ID");
		name_label.setVisible(true);
		name_text.setVisible(true);
		name_text.clear();

		phone_label.setText("Product ID");
		phone_label.setVisible(true);
		phone_text.setVisible(true);
		phone_text.clear();

		address_label.setText("Quantity");
		address_label.setVisible(true);
		address_text.setVisible(true);
		address_text.clear();

		email_label.setText("Date");
		email_label.setVisible(true);
		email_text.setVisible(true);
		email_text.clear();

		price_label.setVisible(false);
		price_text.setVisible(false);

		pur.setItems(purob);
		pur.refresh();

	}

	@FXML
	void discount_click() {
		table.getItems().clear();
		table.getColumns().clear();
		get_old_dis();
		entity_name.setText("Discount");
		table.getColumns().clear();
		dis = (TableView<Discount>) table;

		TableColumn<Discount, String> dis_id = new TableColumn<>("Discount ID");
		dis_id.setCellValueFactory(new PropertyValueFactory<>("discount_id"));

		TableColumn<Discount, String> dis_type = new TableColumn<>("Discount Type ");
		dis_type.setCellValueFactory(new PropertyValueFactory<>("discount_type"));

		TableColumn<Discount, String> dis_value = new TableColumn<>("Discount Value ");
		dis_value.setCellValueFactory(new PropertyValueFactory<>("discount_value"));

		TableColumn<Discount, String> prod_id = new TableColumn<>("Product ID");
		prod_id.setCellValueFactory(new PropertyValueFactory<>("product_id"));

		dis.getColumns().addAll(dis_id, dis_type, dis_value, prod_id);

		id_label.setText("Discount ID");
		id_label.setVisible(true);
		id_text.setVisible(true);
		id_text.clear();

		name_label.setText("Discount Type");
		name_label.setVisible(true);
		name_text.setVisible(true);
		name_text.clear();

		phone_label.setText("Discount Value");
		phone_label.setVisible(true);
		phone_text.setVisible(true);
		phone_text.clear();

		address_label.setText("Product ID");
		address_label.setVisible(true);
		address_text.setVisible(true);
		address_text.clear();

		email_label.setVisible(false);
		email_text.setVisible(false);

		price_label.setVisible(false);
		price_text.setVisible(false);

		dis.setItems(disob);
		dis.refresh();

	}

	@FXML
	void invoices_click() {
		table.getItems().clear();
		table.getColumns().clear();
		get_old_inv();
		entity_name.setText("Invoices");
		table.getColumns().clear();
		inv = (TableView<Invoices>) table;

		TableColumn<Invoices, String> inv_id = new TableColumn<>("Invoices ID");
		inv_id.setCellValueFactory(new PropertyValueFactory<>("Invoices_ID"));

		TableColumn<Invoices, String> or_id = new TableColumn<>("Order ID");
		or_id.setCellValueFactory(new PropertyValueFactory<>("Order_ID"));

		TableColumn<Invoices, String> inv_date = new TableColumn<>("Invoices Date ");
		inv_date.setCellValueFactory(new PropertyValueFactory<>("Invoices_Date"));

		TableColumn<Invoices, String> inv_to_am = new TableColumn<>("Invoices Total Amount");
		inv_to_am.setCellValueFactory(new PropertyValueFactory<>("Invoices_Total_Amount"));

		inv.getColumns().addAll(inv_id, or_id, inv_date, inv_to_am);

		id_label.setText("Invoices ID");
		id_label.setVisible(true);
		id_text.setVisible(true);
		id_text.clear();

		name_label.setText("Order ID");
		name_label.setVisible(true);
		name_text.setVisible(true);
		name_text.clear();

		phone_label.setText("Invoices Date");
		phone_label.setVisible(true);
		phone_text.setVisible(true);
		phone_text.clear();

		address_label.setText("Invoices Total Amount");
		address_label.setVisible(true);
		address_text.setVisible(true);
		address_text.clear();

		email_label.setVisible(false);
		email_text.setVisible(false);

		price_label.setVisible(false);
		price_text.setVisible(false);

		inv.setItems(invob);
		inv.refresh();

	}

	@FXML
	void return_click() {
		table.getItems().clear();
		table.getColumns().clear();
		get_old_ret();
		entity_name.setText("Return");
		table.getColumns().clear();
		ret = (TableView<Return>) table;

		TableColumn<Return, String> ret_id = new TableColumn<>("Return ID");
		ret_id.setCellValueFactory(new PropertyValueFactory<>("return_id"));

		TableColumn<Return, String> or_id = new TableColumn<>("Order ID");
		or_id.setCellValueFactory(new PropertyValueFactory<>("Order_id"));

		TableColumn<Return, String> ret_res = new TableColumn<>("Return Reason");
		ret_res.setCellValueFactory(new PropertyValueFactory<>("return_reason"));

		ret.getColumns().addAll(ret_id, or_id, ret_res);

		id_label.setText("Return ID");
		id_label.setVisible(true);
		id_text.setVisible(true);
		id_text.clear();

		name_label.setText("Order ID");
		name_label.setVisible(true);
		name_text.setVisible(true);
		name_text.clear();

		phone_label.setText("Return Reason");
		phone_label.setVisible(true);
		phone_text.setVisible(true);
		phone_text.clear();

		address_label.setVisible(false);
		address_text.setVisible(false);

		email_label.setVisible(false);
		email_text.setVisible(false);

		price_label.setVisible(false);
		price_text.setVisible(false);

		ret.setItems(retob);
		ret.refresh();

	}

	@FXML
	void shop_click() {
		table.getItems().clear();
		table.getColumns().clear();
		get_old_shop();
		entity_name.setText("Shop");
		table.getColumns().clear();
		sho = (TableView<Shop>) table;

		TableColumn<Shop, String> sho_id = new TableColumn<>("Shop ID");
		sho_id.setCellValueFactory(new PropertyValueFactory<>("Shop_ID"));

		TableColumn<Shop, String> sho_name = new TableColumn<>("Shop Name");
		sho_name.setCellValueFactory(new PropertyValueFactory<>("Shop_name"));

		TableColumn<Shop, String> sho_add = new TableColumn<>("Shop Address");
		sho_add.setCellValueFactory(new PropertyValueFactory<>("Shop_address"));

		TableColumn<Shop, String> emp_id = new TableColumn<>("Employee ID");
		emp_id.setCellValueFactory(new PropertyValueFactory<>("employee_ID"));

		TableColumn<Shop, String> sup_id = new TableColumn<>("Supplier ID");
		sup_id.setCellValueFactory(new PropertyValueFactory<>("supplier_ID"));

		sho.getColumns().addAll(sho_id, sho_name, sho_add, emp_id, sup_id);

		id_label.setText("Shop ID");
		id_label.setVisible(true);
		id_text.setVisible(true);
		id_text.clear();

		name_label.setText("Shop Name");
		name_label.setVisible(true);
		name_text.setVisible(true);
		name_text.clear();

		phone_label.setText("Shop Address");
		phone_label.setVisible(true);
		phone_text.setVisible(true);
		phone_text.clear();

		address_label.setText("Employee ID");
		address_label.setVisible(true);
		address_text.setVisible(true);
		address_text.clear();

		email_label.setText("Supplier ID");
		email_label.setVisible(true);
		email_text.setVisible(true);
		email_text.clear();

		price_label.setVisible(false);
		price_text.setVisible(false);

		sho.setItems(shoob);
		sho.refresh();

	}

	@FXML
	private void statistics_click() {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("statistics.fxml"));
			Parent root = loader.load();

			Stage stage = new Stage();
			stage.setTitle("Statistics");
			stage.setScene(new Scene(root));
			stage.show();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@FXML
	void Add_function() {

		switch (entity_name.getText()) {

		case "Customer":

			id_text.setEditable(false);

			if (is_null_or_empty(name_text.getText()) || is_null_or_empty(address_text.getText())
					|| is_null_or_empty(phone_text.getText()) || is_null_or_empty(email_text.getText())) {

				to_show_Alert.Error_Alert("errror", " you must dont let any fields empty please fill it all ");
				return;
			}

			if (!check_if_Digit(phone_text.getText())) {

				to_show_Alert.Error_Alert("errror", "the phone number must contain only numbers");
				return;
			}

			if (!check_coorect_email(email_text.getText())) {

				to_show_Alert.Error_Alert("errror", "the eamil you enter has an error please check it again");
				return;
			}

			cust = new Customer(name_text.getText(), address_text.getText(), phone_text.getText(),
					email_text.getText());
			addCustomer(cust);
			loadNewCustomers();
			to_show_Alert.Information_Alert("insert", "the Customer has been added successfully");
			break;

		case "Product":

			id_text.setEditable(false);

			if (is_null_or_empty(name_text.getText()) || is_null_or_empty(address_text.getText())
					|| is_null_or_empty(phone_text.getText()) || is_null_or_empty(email_text.getText())) {

				to_show_Alert.Error_Alert("errror", "you should fill all the feilds please check again");
				return;
			}

			if (!check_if_Digit(address_text.getText()) || !check_if_Digit(phone_text.getText())) {

				to_show_Alert.Error_Alert("errror",
						"the price and the quantity of the product should contain only digits");
				return;
			}

			if (!check_if_Digit(email_text.getText().trim())) {

				to_show_Alert.Error_Alert("erorrr", "the Category ID must be numbers only");
				return;
			}

			if (!check_fk("category", "category_id", email_text.getText().trim())) {

				to_show_Alert.Error_Alert("errror",
						"the category ID you want to insert to it does not exist please insert it and try again");
				return;
			}

			product = new Product(phone_text.getText(), email_text.getText(), name_text.getText(),
					address_text.getText());
			addproduct(product);
			loadCategoryDistribution();
			loadTopProduct();
			to_show_Alert.Information_Alert("insert", "the Product has been added successfully");
			break;

		case "Category":

			id_text.setEditable(false);

			if (is_null_or_empty(name_text.getText()) || is_null_or_empty(phone_text.getText())) {

				to_show_Alert.Error_Alert("errrror", "the category name and descriprion must be full not empty");
				return;
			}

			Category = new Category(name_text.getText(), phone_text.getText());
			addcategory(Category);
			to_show_Alert.Information_Alert("insert", "the Category has been added successfully");
			break;

		case "Supplier":

			id_text.setEditable(false);

			if (is_null_or_empty(name_text.getText()) || is_null_or_empty(phone_text.getText())
					|| is_null_or_empty(address_text.getText())) {

				to_show_Alert.Error_Alert("errror", "you must fill the text feiald dont let any one empty");
				return;
			}

			if (!check_if_Digit(phone_text.getText())) {

				to_show_Alert.Error_Alert("errror", "the supplier phone number must be numbers only");
				return;
			}

			Supplier sup = new Supplier(name_text.getText(), phone_text.getText(), address_text.getText());
			addsupplier(sup);
			to_show_Alert.Information_Alert("insert", "the Supplier has been added successfully");
			break;

		case "Employee":

			id_text.setEditable(false);

			if (is_null_or_empty(name_text.getText()) || is_null_or_empty(phone_text.getText())
					|| is_null_or_empty(address_text.getText())) {

				to_show_Alert.Error_Alert("errror", "you must fill the all text fielad dont let any one empty");
				return;
			}

			if (!check_if_Digit(phone_text.getText())) {

				to_show_Alert.Error_Alert("errorr", "the salary of the employee must be just numbers");
				return;
			}

			employee em = new employee(phone_text.getText().trim(), name_text.getText().trim(),
					address_text.getText().trim());
			addemp(em);
			to_show_Alert.Information_Alert("insert", "the Employee has been added successfully");
			break;

		case "Invoices":

			id_text.setEditable(false);

			if (is_null_or_empty(phone_text.getText())) {

				to_show_Alert.Error_Alert("errror", "the invoices date must be full dont let it empty");
				return;
			}

			if (is_null_or_empty(name_text.getText()) || !check_if_Digit(name_text.getText())) {

				to_show_Alert.Error_Alert("error", "the order id must be numbers only");
				return;
			}

			if (is_null_or_empty(address_text.getText()) || !check_if_Digit(address_text.getText())) {

				to_show_Alert.Error_Alert("errror", "the totoal amount must be number only");
				return;
			}

			if (!check_fk("orders", "order_id", name_text.getText().trim())) {

				to_show_Alert.Error_Alert("eerror",
						"the order id you want to make an invoices to it is not exist please add it and try again");
				return;
			}

			Invoices in = new Invoices(phone_text.getText(), address_text.getText(), name_text.getText());
			addinv(in);
			loadTotalRevenue();
			to_show_Alert.Information_Alert("insert", "the Invoises has been added susseffuly");
			break;

		case "Order":

			id_text.setEditable(false);

			if (is_null_or_empty(address_text.getText()) || !check_if_Digit(address_text.getText())) {

				to_show_Alert.Error_Alert("errror", "the Customer ID must be full and contain only numbers");
				return;
			}

			if (is_null_or_empty(email_text.getText()) || !check_if_Digit(email_text.getText())) {

				to_show_Alert.Error_Alert("errror", "the Employee ID must be full and contain only numbers");
				return;
			}

			if (is_null_or_empty(phone_text.getText()) || !check_if_Digit(phone_text.getText().trim())) {

				to_show_Alert.Error_Alert("errrror", "the total price of the order must be only numbers");
				return;
			}

			if (is_null_or_empty(name_text.getText())) {

				to_show_Alert.Error_Alert("errrror", "the order date must be full not empty");
				return;
			}

			if (!check_fk("Customer", "customer_ID", address_text.getText().trim())) {

				to_show_Alert.Error_Alert("errror",
						"the customer id you want to insert to it is not exist please add it and try again");
				return;
			}

			if (!check_fk("Employee", "Employee_ID", email_text.getText().trim())) {

				to_show_Alert.Error_Alert("errror",
						"the employee id you want to insert to it is not exist please add it and try again");
				return;
			}

			Order or = new Order(name_text.getText(), phone_text.getText(), address_text.getText(),
					email_text.getText());
			addord(or);
			loadDashboardCharts();
			to_show_Alert.Information_Alert("insert", "the Order has been added successfully");
			break;

		case "Discount":

			id_text.setEditable(false);

			if (is_null_or_empty(name_text.getText()) || is_null_or_empty(phone_text.getText())
					|| is_null_or_empty(address_text.getText())) {

				to_show_Alert.Error_Alert("errorr", "you must fill all feiald dont let any one empty");
				return;
			}

			if (!check_if_Digit(phone_text.getText())) {

				to_show_Alert.Error_Alert("errrroor", "the discount value should be numbers only");
				return;
			}

			if (!check_if_Digit(address_text.getText())) {

				to_show_Alert.Error_Alert("errrroor", "the product ID must be numbers only");
				return;
			}

			if (!check_fk("Product", "product_ID", address_text.getText().trim())) {

				to_show_Alert.Error_Alert("errroorr",
						"the product ID you want to insert to it is not exist please add it and try again");
				return;
			}

			Discount di = new Discount(name_text.getText(), phone_text.getText(), address_text.getText());
			adddis(di);
			to_show_Alert.Information_Alert("insert", "the Discount has been added susseffuly");
			break;

		case "Shop":

			id_text.setEditable(false);

			if (is_null_or_empty(name_text.getText()) || is_null_or_empty(phone_text.getText())
					|| is_null_or_empty(address_text.getText()) || is_null_or_empty(email_text.getText())) {

				to_show_Alert.Error_Alert("errrrorr", "the text feilds should be full not empty please fill it again");
				return;
			}

			if (!check_if_Digit(address_text.getText())) {

				to_show_Alert.Error_Alert("errrrror", "the employee id must be numbers only please try again");
				return;
			}

			if (!check_if_Digit(email_text.getText())) {

				to_show_Alert.Error_Alert("errrrror", "the supplier id must be numbers only please try again");
				return;
			}

			if (!check_fk("Employee", "Employee_ID", address_text.getText().trim())) {
				to_show_Alert.Error_Alert("errorrr",
						"the employee id you want to insert it is not found please add it and try again later");
				return;
			}

			if (!check_fk("Supplier", "Supplier_ID", email_text.getText().trim())) {
				to_show_Alert.Error_Alert("errorrr",
						"the supplier id you want to insert to it is not exist please add it and try again later");
				return;
			}

			Shop sh = new Shop(name_text.getText(), phone_text.getText(), address_text.getText(), email_text.getText());
			addsh(sh);
			to_show_Alert.Information_Alert("insert", "the Shop has been added susseffuly");
			break;

		case "Warehouse":

			id_text.setEditable(false);

			if (is_null_or_empty(name_text.getText()) || is_null_or_empty(phone_text.getText())) {
				to_show_Alert.Error_Alert("error", "Warehouse name and location must be filled");
				return;
			}

			Warehouse wa = new Warehouse(name_text.getText().trim(), phone_text.getText().trim());
			addwarh(wa);
			to_show_Alert.Information_Alert("insert", "the Warehouse has been added successfully");
			break;
			
		case "Stock":

			id_text.setEditable(false);

			if (is_null_or_empty(name_text.getText()) || is_null_or_empty(phone_text.getText())
					|| is_null_or_empty(address_text.getText()) || is_null_or_empty(email_text.getText())) {

				to_show_Alert.Error_Alert("error", "fill all fields (product, warehouse, quantity, last update)");
				return;
			}

			if (!check_if_Digit(name_text.getText()) || !check_if_Digit(phone_text.getText())
					|| !check_if_Digit(address_text.getText())) {

				to_show_Alert.Error_Alert("error", "Product ID, Warehouse ID, Quantity must be numbers");
				return;
			}

			if (!check_fk("Product", "product_ID", name_text.getText().trim())) {
				to_show_Alert.Error_Alert("error", "Product ID not exists");
				return;
			}

			if (!check_fk("Warehouse", "warehouse_id", phone_text.getText().trim())) {
				to_show_Alert.Error_Alert("error", "Warehouse ID not exists");
				return;
			}

			stock = new Stock(name_text.getText().trim(), phone_text.getText().trim(), address_text.getText().trim(),
					email_text.getText().trim());

			addstock(stock);
			to_show_Alert.Information_Alert("insert", "Stock added successfully");
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();
			break;
			
		case "Purchases":

			id_text.setEditable(false);

			if (is_null_or_empty(name_text.getText()) || !check_if_Digit(name_text.getText())) {

				to_show_Alert.Error_Alert("error", "the Supplier ID should be exist number only");
				return;
			}

			if (is_null_or_empty(phone_text.getText()) || !check_if_Digit(phone_text.getText())) {

				to_show_Alert.Error_Alert("errorr", "the Product ID should be exist number only");
				return;
			}

			if (is_null_or_empty(address_text.getText()) || !check_if_Digit(address_text.getText())) {

				to_show_Alert.Error_Alert("errorr", "the quantity should be number only and not empty");
				return;
			}

			if (is_null_or_empty(email_text.getText())) {

				to_show_Alert.Error_Alert("errorr", "the date of the purchasess must be not empty");
				return;
			}

			if (!check_fk("Supplier", "Supplier_ID", name_text.getText().trim())) {
				to_show_Alert.Error_Alert("errorr",
						"the supplier ID you want to insert to it is not exist please add it and try again");
				return;
			}

			if (!check_fk("Product", "product_ID", phone_text.getText().trim())) {
				to_show_Alert.Error_Alert("errorr",
						"the product ID you want to insert to it is not exits please add it and try again");
				return;
			}

			Purchases pu = new Purchases(name_text.getText(), phone_text.getText(), address_text.getText(),
					email_text.getText());
			addpur(pu);
			to_show_Alert.Information_Alert("insert", "the Purchases has been added successfully");
			break;

		case "Return":

			id_text.setEditable(false);

			if (is_null_or_empty(name_text.getText()) || is_null_or_empty(phone_text.getText())) {

				to_show_Alert.Error_Alert("errrorr", "the feiald must be not empty please fill ir again");
				return;
			}

			if (!check_if_Digit(name_text.getText())) {

				to_show_Alert.Error_Alert("errrorr", "the order ID must be numbers only");
				return;
			}

			if (!check_fk("orders", "order_id", name_text.getText().trim())) {
				to_show_Alert.Error_Alert("errorrr",
						"the order id you want to insert to it is not exist please add it and try later");
				return;
			}

			Return re = new Return(name_text.getText(), phone_text.getText());
			addret(re);
			to_show_Alert.Information_Alert("insert", "the Return has been added susseffuly");
			break;

		default:

			System.out.println("No entity selcted");
		}
	}

	private void addCustomer(Customer cus) {

		String SQL = "INSERT INTO Customer (name, address, phone, email) VALUES (?, ?, ?, ?)";

		try (Connection c = connectDB();
				PreparedStatement p = c.prepareStatement(SQL, Statement.RETURN_GENERATED_KEYS)) {

			p.setString(1, cus.getCustomer_name());
			p.setString(2, cus.getCustomer_address());
			p.setString(3, cus.getCustomer_phone());
			p.setString(4, cus.getCustomer_email());

			p.executeUpdate();

			try (ResultSet res = p.getGeneratedKeys()) {

				if (res.next()) {

					cus.setCustomer_ID(String.valueOf(res.getInt(1)));
				}

			}

			cusar.add(cus);
			cusob.add(cus);
			id_text.clear();
			name_text.clear();
			address_text.clear();
			phone_text.clear();
			email_text.clear();

		} catch (Exception e) {

			System.out.println("Connection Closed " + cusar.size());
			e.printStackTrace();
		}

	}

	private void addproduct(Product pr) {

		String sql = "INSERT INTO Product (price, category_id, prod_name, quantity) VALUES (?, ?, ?, ?)";

		try (Connection c = connectDB();
				PreparedStatement p = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

			p.setInt(1, Integer.parseInt(pr.getProduct_price()));
			p.setInt(2, Integer.parseInt(pr.getCategory_ID()));
			p.setString(3, pr.getProduct_name());
			p.setInt(4, Integer.parseInt(pr.getProduct_quantity()));

			p.executeUpdate();

			try (ResultSet res = p.getGeneratedKeys()) {

				if (res.next()) {

					pr.setProduct_ID(String.valueOf(res.getInt(1)));
				}
			}

			prodar.add(pr);
			prodob.add(pr);
			id_text.clear();
			name_text.clear();
			address_text.clear();
			phone_text.clear();
			email_text.clear();

		}

		catch (Exception e) {

			to_show_Alert.Error_Alert("errror", "the product you want to add have a proplem please check it again");
			System.out.println("Connection Closed " + cusar.size());
			e.printStackTrace();
		}

	}

	private void addcategory(Category cat) {

		String SQL = "INSERT INTO category (cate_name, cate_description) VALUES (? , ?)";

		try (Connection c = connectDB();
				PreparedStatement p = c.prepareStatement(SQL, Statement.RETURN_GENERATED_KEYS)) {

			p.setString(1, cat.getCategory_name());
			p.setString(2, cat.getCategory_description());

			p.executeUpdate();

			try (ResultSet res = p.getGeneratedKeys()) {

				if (res.next()) {

					cat.setCategoy_ID(String.valueOf(res.getInt(1)));
				}
			}
			catar.add(cat);
			catob.add(cat);
			id_text.clear();
			name_text.clear();
			address_text.clear();
			phone_text.clear();
			email_text.clear();

		} catch (Exception e) {

			to_show_Alert.Error_Alert("error", "you have a proplem in add a new category please cheack again");
			System.out.println("Connection Closed " + catar.size());
			e.printStackTrace();
		}
	}

	private void addsupplier(Supplier sup) {

		String SQL = "INSERT INTO Supplier (name, phone, address) VALUES (?, ?, ?)";

		try (Connection c = connectDB();
				PreparedStatement p = c.prepareStatement(SQL, Statement.RETURN_GENERATED_KEYS)) {

			p.setString(1, sup.getSupplier_name());
			p.setString(2, sup.getSupplier_phone());
			p.setString(3, sup.getSupplier_address());

			p.executeUpdate();

			try (ResultSet res = p.getGeneratedKeys()) {

				if (res.next()) {

					sup.setSupplier_ID(String.valueOf(res.getInt(1)));
				}

			}
			supar.add(sup);
			supob.add(sup);
			id_text.clear();
			name_text.clear();
			address_text.clear();
			phone_text.clear();
			email_text.clear();

		} catch (Exception e) {

			to_show_Alert.Error_Alert("errror", "you have an error in adding this supplier please try again");
			System.out.println("Connection Closed " + supar.size());
			e.printStackTrace();
		}
	}

	private void addemp(employee em) {

		String SQL = "INSERT INTO Employee (Salary, Name, Position) VALUES (? , ?, ?)";

		try (Connection c = connectDB();
				PreparedStatement p = c.prepareStatement(SQL, Statement.RETURN_GENERATED_KEYS)) {

			p.setInt(1, Integer.parseInt(em.getSalary()));
			p.setString(2, em.getName());
			p.setString(3, em.getPostion());

			p.executeUpdate();

			try (ResultSet res = p.getGeneratedKeys()) {

				if (res.next()) {

					em.setEmp_ID(String.valueOf(res.getInt(1)));

				}

			}

			empar.add(em);
			empob.add(em);
			id_text.clear();
			name_text.clear();
			address_text.clear();
			phone_text.clear();
			email_text.clear();

		} catch (Exception e) {

			to_show_Alert.Error_Alert("errror",
					"the employee you insert have a proplem please chcek it again and try again");
			System.out.println("Connection Closed " + empar.size());
			e.printStackTrace();
		}
	}

	private void addinv(Invoices in) {

		System.out.println(id_text.getText() + " " + name_text.getText() + " " + phone_text.getText() + " "
				+ address_text.getText());
		String SQL = "INSERT INTO Invoices (in_date, total_amount, order_id) VALUES (?, ?, ?)";

		try (Connection c = connectDB();
				PreparedStatement p = c.prepareStatement(SQL, Statement.RETURN_GENERATED_KEYS)) {

			p.setString(1, in.getInvoices_Date());
			p.setString(2, in.getInvoices_Total_Amount());
			p.setInt(3, Integer.parseInt(in.getOrder_ID()));

			p.executeUpdate();

			try (ResultSet res = p.getGeneratedKeys()) {

				if (res.next()) {

					in.setInvoices_ID(String.valueOf(res.getInt(1)));
				}
			}

			invar.add(in);
			invob.add(in);
			id_text.clear();
			name_text.clear();
			address_text.clear();
			phone_text.clear();
			email_text.clear();

		} catch (Exception e) {

			to_show_Alert.Error_Alert("errorr", e.getMessage());
			System.out.println("Connection Closed " + supar.size());
			e.printStackTrace();
		}
	}

	private void addord(Order or) {

		System.out.println(id_text.getText() + "" + name_text.getText() + "" + phone_text.getText() + " "
				+ address_text.getText() + "" + email_text.getText());
		String SQL = "INSERT INTO orders (customer_Id, employee_id, total_price, order_date) VALUES (? , ? , ? , ?)";

		try (Connection c = connectDB();
				PreparedStatement p = c.prepareStatement(SQL, Statement.RETURN_GENERATED_KEYS)) {

			p.setInt(1, Integer.parseInt(or.getCustomer_ID()));
			p.setInt(2, Integer.parseInt(or.getEmployee_ID()));
			p.setInt(3, Integer.parseInt(or.getTotal_price()));
			p.setString(4, or.getOrder_date());

			p.executeUpdate();

			try (ResultSet res = p.getGeneratedKeys()) {

				if (res.next()) {

					or.setOrder_ID(String.valueOf(res.getInt(1)));
				}
			}

			ordar.add(or);
			ordob.add(or);
			id_text.clear();
			name_text.clear();
			address_text.clear();
			phone_text.clear();
			email_text.clear();

		} catch (Exception e) {

			to_show_Alert.Error_Alert("error", "something error when addding this order please add it again");
			System.out.println("Connection Closed " + ordar.size());
			e.printStackTrace();
		}
	}

	private void adddis(Discount di) {

		System.out.println(id_text.getText() + " " + name_text.getText() + " " + phone_text.getText() + " "
				+ address_text.getText());

		String SQL = "INSERT INTO discount (dis_type, dis_value, product_id) VALUES (?,?,?)";

		try (Connection c = connectDB();
				PreparedStatement p = c.prepareStatement(SQL, Statement.RETURN_GENERATED_KEYS)) {

			p.setString(1, di.getDiscount_type());
			p.setInt(2, Integer.parseInt(di.getDiscount_value()));
			p.setInt(3, Integer.parseInt(di.getProduct_id()));

			p.executeUpdate();

			try (ResultSet res = p.getGeneratedKeys()) {

				if (res.next()) {

					di.setDiscount_id(String.valueOf(res.getInt(1)));
				}

			}
			disar.add(di);
			disob.add(di);
			id_text.clear();
			name_text.clear();
			address_text.clear();
			phone_text.clear();

		} catch (Exception e) {
			to_show_Alert.Error_Alert("errror",
					"the discount yoy want to insert have a problem please try again later");
			System.out.println("Connection Closed " + supar.size());
			e.printStackTrace();
		}
	}

	private void addsh(Shop sh) {

		System.out.println(id_text.getText() + " " + name_text.getText() + " " + phone_text.getText() + " "
				+ address_text.getText() + " " + email_text.getText());
		String SQL = "INSERT INTO shop (shop_name, shop_address, employee_id, supplier_id) VALUES (?, ?, ?, ?)";

		try (Connection c = connectDB();
				PreparedStatement p = c.prepareStatement(SQL, Statement.RETURN_GENERATED_KEYS)) {

			p.setString(1, sh.getShop_name());
			p.setString(2, sh.getShop_address());
			p.setInt(3, Integer.parseInt(sh.getEmployee_ID()));
			p.setInt(4, Integer.parseInt(sh.getSupplier_ID()));

			p.executeUpdate();

			try (ResultSet res = p.getGeneratedKeys()) {

				if (res.next()) {

					sh.setShop_ID(String.valueOf(res.getInt(1)));
				}

			}

			shoar.add(sh);
			shoob.add(sh);
			id_text.clear();
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();

		} catch (Exception e) {

			System.out.println("Connection Closed " + shoar.size());
			e.printStackTrace();
		}
	}

	private void addwarh(Warehouse wa) {

		String SQL = "INSERT INTO Warehouse (war_name, location) VALUES (?, ?)";

		try (Connection c = connectDB();
				PreparedStatement p = c.prepareStatement(SQL, Statement.RETURN_GENERATED_KEYS)) {

			p.setString(1, wa.getWarehouse_name());
			p.setString(2, wa.getWarehouse_location());

			p.executeUpdate();

			try (ResultSet res = p.getGeneratedKeys()) {
				if (res.next())
					wa.setWarehouse_ID(String.valueOf(res.getInt(1)));
			}

			warhar.add(wa);
			warhob.add(wa);

			id_text.clear();
			name_text.clear();
			phone_text.clear();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private ArrayList<Invoices> invar = new ArrayList<Invoices>();
	private ObservableList<Invoices> invob = FXCollections.observableArrayList();
	private ArrayList<Shop> shoar = new ArrayList<Shop>();
	private ObservableList<Shop> shoob = FXCollections.observableArrayList();
	private ArrayList<Warehouse> warhar = new ArrayList<Warehouse>();

	private void addstock(Stock s) {

		String SQL = "INSERT INTO stock (product_id, warehouse_id, quantity, last_update) VALUES (?, ?, ?, ?)";

		try (Connection c = connectDB();
				PreparedStatement p = c.prepareStatement(SQL, Statement.RETURN_GENERATED_KEYS)) {

			p.setInt(1, Integer.parseInt(s.getProduct_id()));
			p.setInt(2, Integer.parseInt(s.getWarehouse_id()));
			p.setInt(3, Integer.parseInt(s.getQuantity()));
			p.setString(4, s.getLast_update());

			p.executeUpdate();

			stocar.add(s);
			stocob.add(s);

			id_text.clear();
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();

		} catch (Exception e) {
			to_show_Alert.Error_Alert("error", e.getMessage());
			e.printStackTrace();
		}
	}

	private void addpur(Purchases pu) {

		System.out.println(id_text.getText() + " " + name_text.getText() + " " + phone_text.getText() + " "
				+ address_text.getText() + " " + email_text.getText());
		String SQL = "INSERT INTO Purchases (supplier_id, product_id, quantity, p_date) VALUES (?, ? ,? ,?)";

		try (Connection c = connectDB();
				PreparedStatement p = c.prepareStatement(SQL, Statement.RETURN_GENERATED_KEYS)) {

			p.setInt(1, Integer.parseInt(pu.getSupplier_ID()));
			p.setInt(2, Integer.parseInt(pu.getProduct_ID()));
			p.setInt(3, Integer.parseInt(pu.getQuantity()));
			p.setString(4, pu.getDate());

			p.executeUpdate();

			try (ResultSet res = p.getGeneratedKeys()) {

				if (res.next()) {

					pu.setPurchases_ID(String.valueOf(res.getInt(1)));
				}
			}

			purar.add(pu);
			purob.add(pu);
			id_text.clear();
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();

		} catch (Exception e) {

			to_show_Alert.Error_Alert("errror",
					"the purchasse you want to add have something wrong please add it again");
			System.out.println("Connection Closed " + warhar.size());
			e.printStackTrace();
		}
	}

	private void addret(Return re) {

		System.out.println(id_text.getText() + " " + name_text.getText() + " " + phone_text.getText());
		String SQL = "INSERT INTO Return_in (order_id, reason) VALUES (?, ?)";

		try (Connection c = connectDB();
				PreparedStatement p = c.prepareStatement(SQL, Statement.RETURN_GENERATED_KEYS)) {

			p.setInt(1, Integer.parseInt(re.getOrder_id()));
			p.setString(2, re.getReturn_reason());

			p.executeUpdate();

			try (ResultSet res = p.getGeneratedKeys()) {

				if (res.next()) {

					re.setReturn_id(String.valueOf(res.getInt(1)));
				}

			}

			retar.add(re);
			retob.add(re);
			id_text.clear();
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();

		} catch (Exception e) {

			System.out.println("Connection Closed " + retar.size());
			e.printStackTrace();
		}
	}

	private void get_old_coust() {

		try {

			cusar.clear();
			Connection c = connectDB();
			Statement stat = c.createStatement();
			ResultSet res = stat.executeQuery("Select * from Customer");

			while (res.next()) {

				Customer cus = new Customer(res.getString("customer_ID"), res.getString("name"),
						res.getString("address"), res.getString("phone"), res.getString("email"));

				cusar.add(cus);
				cusob.add(cus);

				if (cus == null) {

					this.cus.setItems(cusob);

				}
			}

			res.close();
			stat.close();
			c.close();

		} catch (Exception e) {

			System.out.println(e.getMessage());
			e.printStackTrace();
		}

	}

	private void get_old_prod() {

		try {

			prodar.clear();
			Connection c = connectDB();
			Statement stat = c.createStatement();
			ResultSet res = stat.executeQuery("Select * from Product");

			while (res.next()) {

				Product pro = new Product(res.getString("product_ID"), res.getString("price"),
						res.getString("category_id"), res.getString("prod_name"), res.getString("quantity"));
				prodar.add(pro);
				prodob.add(pro);

				if (pro == null) {

					this.prod.setItems(prodob);

				}
			}

			res.close();
			stat.close();
			c.close();

		} catch (Exception e) {

			System.out.println(e.getMessage());
			e.printStackTrace();
		}

	}

	private void get_old_cat() {

		try {

			catar.clear();
			Connection c = connectDB();
			Statement stat = c.createStatement();
			ResultSet res = stat.executeQuery("Select * from category");

			while (res.next()) {

				Category cate = new Category(res.getString("category_id"), res.getString("cate_name"),
						res.getString("cate_description"));

				catar.add(cate);
				catob.add(cate);

				if (cate == null) {

					this.cat.setItems(catob);

				}
			}

			res.close();
			stat.close();
			c.close();

		} catch (Exception e) {

			System.out.println(e.getMessage());
			e.printStackTrace();
		}

	}

	private void get_old_sup() {

		try {

			supar.clear();
			Connection c = connectDB();
			Statement stat = c.createStatement();
			ResultSet res = stat.executeQuery("Select * from Supplier");

			while (res.next()) {

				Supplier su = new Supplier(res.getString("Supplier_ID"), res.getString("name"), res.getString("phone"),
						res.getString("address"));

				supar.add(su);
				supob.add(su);

				if (su == null) {

					this.sup.setItems(supob);

				}
			}

			res.close();
			stat.close();
			c.close();

		} catch (Exception e) {

			System.out.println(e.getMessage());
			e.printStackTrace();
		}

	}

	private void get_old_emp() {

		try {

			empar.clear();
			Connection c = connectDB();
			Statement stat = c.createStatement();
			ResultSet res = stat.executeQuery("Select * from Employee");
			System.out.println(res);

			while (res.next()) {

				employee em = new employee(res.getString("Employee_ID"), res.getString("Name"), res.getString("Salary"),
						res.getString("Position"));

				empar.add(em);
				empob.add(em);

				if (em == null) {

					this.emp.setItems(empob);

				}
			}

			res.close();
			stat.close();
			c.close();

		} catch (

		Exception e) {

			System.out.println(e.getMessage());
			e.printStackTrace();
		}

	}

	private void get_old_inv() {

		try {

			invar.clear();
			Connection c = connectDB();
			Statement stat = c.createStatement();
			ResultSet res = stat.executeQuery("Select * from Invoices");
			System.out.println(res);

			while (res.next()) {

				Invoices in = new Invoices(res.getString("Invoices_ID"), res.getString("in_date"),
						res.getString("total_amount"), res.getString("order_id"));

				invar.add(in);
				invob.add(in);

				if (in == null) {

					this.inv.setItems(invob);

				}
			}

			res.close();
			stat.close();
			c.close();

		} catch (

		Exception e) {

			System.out.println(e.getMessage());
			e.printStackTrace();
		}

	}

	private void get_old_ord() {

		try {

			ordar.clear();
			Connection c = connectDB();
			Statement stat = c.createStatement();
			ResultSet res = stat.executeQuery("Select * from orders");
			System.out.println(res);

			while (res.next()) {

				Order or = new Order(res.getString("order_id"), res.getString("order_date"),
						res.getString("total_price"), res.getString("customer_Id"), res.getString("employee_id"));

				ordar.add(or);
				ordob.add(or);

				if (or == null) {

					this.or.setItems(ordob);

				}
			}

			res.close();
			stat.close();
			c.close();

		} catch (

		Exception e) {

			System.out.println(e.getMessage());
			e.printStackTrace();
		}

	}

	private void get_old_dis() {

		try {

			disar.clear();
			Connection c = connectDB();
			Statement stat = c.createStatement();
			ResultSet res = stat.executeQuery("Select * from discount");
			System.out.println(res);

			while (res.next()) {

				Discount di = new Discount(res.getString("Discoutn_ID"), res.getString("dis_type"),
						res.getString("dis_value"), res.getString("product_id"));

				disar.add(di);
				disob.add(di);

				if (di == null) {

					this.dis.setItems(disob);

				}
			}

			res.close();
			stat.close();
			c.close();

		} catch (

		Exception e) {

			System.out.println(e.getMessage());
			e.printStackTrace();
		}

	}

	private void get_old_shop() {

		try {

			shoar.clear();
			Connection c = connectDB();
			Statement stat = c.createStatement();
			ResultSet res = stat.executeQuery("Select * from shop");
			System.out.println(res.toString());

			while (res.next()) {

				Shop sh = new Shop(res.getString("shop_id"), res.getString("shop_name"), res.getString("shop_address"),
						res.getString("employee_id"), res.getString("supplier_id"));

				shoar.add(sh);
				shoob.add(sh);

				if (sh == null) {

					this.sho.setItems(shoob);

				}
			}

			res.close();
			stat.close();
			c.close();

		} catch (

		Exception e) {

			System.out.println(e.getMessage());
			e.printStackTrace();
		}

	}

	private void get_old_war() {
		try {
			warhar.clear();
			warhob.clear();

			Connection c = connectDB();
			Statement stat = c.createStatement();
			ResultSet res = stat.executeQuery("Select * from Warehouse");

			while (res.next()) {

				Warehouse wa = new Warehouse(res.getString("warehouse_id"), res.getString("war_name"),
						res.getString("location"));

				warhar.add(wa);
				warhob.add(wa);
			}

			res.close();
			stat.close();
			c.close();

		} catch (Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

	private void get_old_stock() {
		try {
			stocar.clear();
			stocob.clear();

			Connection c = connectDB();
			Statement stat = c.createStatement();
			ResultSet res = stat.executeQuery("SELECT * FROM stock");

			while (res.next()) {
				Stock s = new Stock(res.getString("warehouse_id"), res.getString("product_id"),
						res.getString("quantity"), res.getString("last_update"));
				stocar.add(s);
				stocob.add(s);
			}

			res.close();
			stat.close();
			c.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void get_old_pur() {
		try {

			purar.clear();
			Connection c = connectDB();
			Statement stat = c.createStatement();
			ResultSet res = stat.executeQuery("Select * from Purchases");
			System.out.println(res.toString());

			while (res.next()) {

				Purchases pu = new Purchases(res.getString("purchases_ID"), res.getString("supplier_id"),
						res.getString("product_id"), res.getString("quantity"), res.getString("p_date"));

				purar.add(pu);
				purob.add(pu);

				if (pu == null) {

					this.pur.setItems(purob);

				}
			}

			res.close();
			stat.close();
			c.close();

		} catch (

		Exception e) {

			System.out.println(e.getMessage());
			e.printStackTrace();
		}

	}

	private void get_old_ret() {

		try {

			retar.clear();
			Connection c = connectDB();
			Statement stat = c.createStatement();
			ResultSet res = stat.executeQuery("Select * from Return_in");
			System.out.println(res.toString());

			while (res.next()) {

				Return retu = new Return(res.getString("Return_ID"), res.getString("order_id"),
						res.getString("reason"));

				retar.add(retu);
				retob.add(retu);

				if (retu == null) {

					this.ret.setItems(retob);

				}
			}

			res.close();
			stat.close();
			c.close();

		} catch (

		Exception e) {

			System.out.println(e.getMessage());
			e.printStackTrace();
		}

	}

	@FXML
	void show_row_table() {

		Object selected = table.getSelectionModel().getSelectedItem();
		if (selected == null)
			return;

		switch (entity_name.getText()) {

		case "Customer": {
			Customer c = (Customer) selected;
			id_text.setText(c.getCustomer_ID());
			id_text.setEditable(false);
			name_text.setText(c.getCustomer_name());
			phone_text.setText(c.getCustomer_phone());
			address_text.setText(c.getCustomer_address());
			email_text.setText(c.getCustomer_email());
			break;
		}

		case "Product": {
			Product p = (Product) selected;
			id_text.setText(p.getProduct_ID());
			id_text.setEditable(false);
			name_text.setText(p.getProduct_name());
			phone_text.setText(p.getProduct_quantity());
			address_text.setText(p.getProduct_price());
			email_text.setText(p.getCategory_ID());
			break;
		}

		case "Category": {
			Category ca = (Category) selected;
			id_text.setText(ca.getCategoy_ID());
			id_text.setEditable(false);
			name_text.setText(ca.getCategory_name());
			phone_text.setText(ca.getCategory_description());
			address_text.clear();
			email_text.clear();
			break;
		}

		case "Supplier": {
			Supplier s = (Supplier) selected;
			id_text.setText(s.getSupplier_ID());
			id_text.setEditable(false);
			name_text.setText(s.getSupplier_name());
			phone_text.setText(s.getSupplier_phone());
			address_text.setText(s.getSupplier_address());
			email_text.clear();
			break;
		}

		case "Employee": {
			employee e = (employee) selected;
			id_text.setText(e.getEmp_ID());
			id_text.setEditable(false);
			name_text.setText(e.getName());
			phone_text.setText(e.getSalary());
			address_text.setText(e.getPostion());
			email_text.clear();
			break;
		}

		case "Invoices": {
			Invoices i = (Invoices) selected;
			id_text.setText(i.getInvoices_ID());
			id_text.setEditable(false);
			name_text.setText(i.getOrder_ID());
			phone_text.setText(i.getInvoices_Date());
			address_text.setText(i.getInvoices_Total_Amount());
			email_text.clear();
			break;
		}

		case "Order": {
			Order o = (Order) selected;
			id_text.setText(o.getOrder_ID());
			id_text.setEditable(false);
			name_text.setText(o.getOrder_date());
			email_text.setText(o.getCustomer_ID());
			phone_text.setText(o.getTotal_price());
			address_text.setText(o.getEmployee_ID());
			break;
		}

		case "Discount": {
			Discount d = (Discount) selected;
			id_text.setText(d.getDiscount_id());
			id_text.setEditable(false);
			name_text.setText(d.getDiscount_type());
			phone_text.setText(d.getDiscount_value());
			address_text.setText(d.getProduct_id());
			email_text.clear();
			break;
		}

		case "Shop": {
			Shop sh = (Shop) selected;
			id_text.setText(sh.getShop_ID());
			id_text.setEditable(false);
			name_text.setText(sh.getShop_name());
			phone_text.setText(sh.getShop_address());
			address_text.setText(sh.getEmployee_ID());
			email_text.setText(sh.getSupplier_ID());
			break;
		}

		case "Warehouse": {
			Warehouse w = (Warehouse) selected;
			id_text.setText(w.getWarehouse_ID());
			id_text.setEditable(false);
			name_text.setText(w.getWarehouse_name());
			phone_text.setText(w.getWarehouse_location());
			address_text.clear();
			email_text.clear();
			break;
		}

		case "Stock": {
			Stock st = (Stock) selected;
			id_text.clear();
			id_text.setEditable(true);

			name_text.setText(st.getProduct_id());
			phone_text.setText(st.getWarehouse_id());
			address_text.setText(st.getQuantity());
			email_text.setText(st.getLast_update());
			break;
		}

		case "Purchases": {
			Purchases pu = (Purchases) selected;
			id_text.setText(pu.getPurchases_ID());
			id_text.setEditable(false);
			name_text.setText(pu.getSupplier_ID());
			phone_text.setText(pu.getProduct_ID());
			address_text.setText(pu.getQuantity());
			email_text.setText(pu.getDate());
			break;
		}

		case "Return": {
			Return r = (Return) selected;
			id_text.setText(r.getReturn_id());
			id_text.setEditable(false);
			name_text.setText(r.getOrder_id());
			phone_text.setText(r.getReturn_reason());
			address_text.clear();
			email_text.clear();
			break;
		}

		default:
			System.out.println("Unknown entity: " + entity_name.getText());
		}
	}

	@FXML
	void Delete_function() {

		switch (entity_name.getText()) {

		case "Customer":

			Customer cust = cus.getSelectionModel().getSelectedItem();
			if (cust == null) {
				to_show_Alert.Error_Alert("errorrr",
						"you dont select any cutomer to delete it please add it first and try again");
				return;
			}

			if (check_fk("orders", "customer_Id", cust.getCustomer_ID())) {

				to_show_Alert.Error_Alert("errorr", "you cant delete this customer because it have an order");
				return;
			}

			delete_cus(cust);
			loadNewCustomers();
			to_show_Alert.Information_Alert("deleted", "the Customer id " + cust.getCustomer_ID() + "has been deleted");
			cus.getItems().remove(cust);
			cus.refresh();
			id_text.clear();
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();
			price_text.clear();
			break;

		case "Product":

			Product pr = prod.getSelectionModel().getSelectedItem();

			if (pr == null) {

				to_show_Alert.Error_Alert("errorr", "you dont selcte any product to delete it plaese selcet one first");
				return;
			}

			if (check_fk("Purchases", "product_id", pr.getProduct_ID())
					|| check_fk("discount", "product_id", pr.getProduct_ID()) || check_fk("stock", "product_id", pr.getProduct_ID())) {

				to_show_Alert.Error_Alert("errorr",
						"you cant delete this product id beacuse it have a relation with other tables");
				return;

			}

			delete_prod(pr);
			loadCategoryDistribution();
			loadTopProduct();
			to_show_Alert.Information_Alert("deleted", "the product id " + pr.getProduct_ID() + "has been deleted");
			prod.getItems().remove(pr);
			prod.refresh();
			id_text.clear();
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();
			price_text.clear();
			break;

		case "Category":

			Category ca = cat.getSelectionModel().getSelectedItem();

			if (ca == null) {

				to_show_Alert.Error_Alert("errorr",
						"you dont select any category to delete it please select one first");
				return;
			}

			if (check_fk("Product", "category_id", ca.getCategoy_ID())) {

				to_show_Alert.Error_Alert("errorrr",
						"you cant delete this category beacuse it have a refrence in product table");
				return;
			}

			delete_cat(ca);
			to_show_Alert.Information_Alert("deleted", "the category id " + ca.getCategoy_ID() + "has been deleted");
			cat.getItems().remove(ca);
			cat.refresh();
			id_text.clear();
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();
			price_text.clear();
			break;

		case "Supplier":

			Supplier su = sup.getSelectionModel().getSelectedItem();

			if (su == null) {

				to_show_Alert.Error_Alert("eroorrr",
						"you dont select any supplier to delete it please select one first");
				return;
			}

			if (check_fk("Purchases", "supplier_id", su.getSupplier_ID())
					|| check_fk("shop", "supplier_id", su.getSupplier_ID())) {

				to_show_Alert.Error_Alert("erorrr",
						"the supplier id you want to delete it have a refrence to onther table");
				return;
			}

			delete_sup(su);
			to_show_Alert.Information_Alert("deleted", "the Supplier id " + su.getSupplier_ID() + "has been deleted");
			sup.getItems().remove(su);
			id_text.clear();
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();
			price_text.clear();
			sup.refresh();
			break;

		case "Employee":

			employee em = emp.getSelectionModel().getSelectedItem();

			if (em == null) {

				to_show_Alert.Error_Alert("erorrr",
						"you dont select any employee to delete it please select one first");
				return;
			}

			if (check_fk("orders", "employee_id", em.getEmp_ID()) || check_fk("shop", "employee_id", em.getEmp_ID())) {

				to_show_Alert.Error_Alert("erorrr",
						"you cant delete this employee beacuse it have a refrences in other tables");
				return;
			}

			delete_emp(em);
			to_show_Alert.Information_Alert("deleted", "the Employee id " + em.getEmp_ID() + "has been deleted");
			emp.getItems().remove(em);
			emp.refresh();
			id_text.clear();
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();
			price_text.clear();
			break;

		case "Invoices":

			Invoices in = inv.getSelectionModel().getSelectedItem();

			if (in == null) {

				to_show_Alert.Error_Alert("erorrr",
						"you dont select any invoices to delete it please select one first");
				return;
			}

			delete_inv(in);
			loadTotalRevenue();
			to_show_Alert.Information_Alert("deleted", "the Invoices id " + in.getInvoices_ID() + "has been deleted");
			inv.getItems().remove(in);
			inv.refresh();
			id_text.clear();
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();
			price_text.clear();
			break;

		case "Order":

			Order ord = or.getSelectionModel().getSelectedItem();

			if (ord == null) {

				to_show_Alert.Error_Alert("erorrr", "you dont select any order please select one first to delete it");
				return;
			}

			if (check_fk("Invoices", "order_id", ord.getOrder_ID())
					|| check_fk("Return_in", "order_id", ord.getOrder_ID())) {

				to_show_Alert.Error_Alert("erorrr",
						"you cant delete this order beacuse it have a refrences to onther table");
				return;
			}

			delete_ord(ord);
			loadDashboardCharts();
			to_show_Alert.Information_Alert("deleted", "the Order id " + ord.getOrder_ID() + "has been deleted");
			or.getItems().remove(ord);
			or.refresh();
			id_text.clear();
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();
			price_text.clear();
			break;

		case "Discount":

			Discount di = dis.getSelectionModel().getSelectedItem();

			if (di == null) {

				to_show_Alert.Error_Alert("errorr",
						"you dont select any discount please select one first to delete it");
				return;
			}

			delete_dis(di);
			to_show_Alert.Information_Alert("deleted", "the Discount id " + di.getDiscount_id() + "has been deleted");
			dis.getItems().remove(di);
			dis.refresh();
			id_text.clear();
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();
			price_text.clear();
			break;

		case "Shop":

			Shop sh = sho.getSelectionModel().getSelectedItem();

			if (sh == null) {

				to_show_Alert.Error_Alert("eorrr", "you dont select any shop please select one first to delete it");
				return;
			}

			delete_shop(sh);
			to_show_Alert.Information_Alert("deleted", "the Shop id " + sh.getShop_ID() + "has been deleted");
			sho.getItems().remove(sh);
			sho.refresh();
			id_text.clear();
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();
			price_text.clear();
			break;

		case "Warehouse":

			Warehouse wa = war.getSelectionModel().getSelectedItem();

			if (wa == null) {

				to_show_Alert.Error_Alert("erorrr",
						"you dont select any warehouse to delete it please select one first");
				return;
			}

			if (check_fk("stock", "warehouse_id", wa.getWarehouse_ID())) {

				to_show_Alert.Error_Alert("errorr",
						"you cant delete this warehouse id beacuse it have a relation with other tables(stock table)");
				return;

			}

			delete_warh(wa);
			to_show_Alert.Information_Alert("deleted", "the Warehouse id " + wa.getWarehouse_ID() + "has been deleted");
			war.getItems().remove(wa);
			war.refresh();
			id_text.clear();
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();
			price_text.clear();
			break;

		case "Stock":

			Stock ss = sto.getSelectionModel().getSelectedItem();
			if (ss == null) {
				to_show_Alert.Error_Alert("error", "select a stock row first");
				return;
			}

			delete_stock(ss);
			to_show_Alert.Information_Alert("deleted",
					"Stock deleted (warehouse_id=" + ss.getWarehouse_id() + ", product_id=" + ss.getProduct_id() + ")");
			sto.getItems().remove(ss);
			sto.refresh();

			id_text.setEditable(true);
			id_text.clear();
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();
			break;
		case "Purchases":

			Purchases pu = pur.getSelectionModel().getSelectedItem();

			if (pu == null) {

				to_show_Alert.Error_Alert("erorrr",
						"you dont select any Purchases to delete it please select one first");
				return;
			}

			String SQL = "DELETE FROM pur_prod WHERE purchases_id = ?";

			try (Connection c = connectDB(); PreparedStatement p = c.prepareStatement(SQL)) {

				p.setInt(1, Integer.parseInt(pu.getPurchases_ID()));
				p.executeUpdate();

			} catch (Exception e) {

				to_show_Alert.Error_Alert("erorrr", e.getMessage());
				e.printStackTrace();
				return;
			}

			delete_pur(pu);
			to_show_Alert.Information_Alert("deleted", "the Purchases id " + pu.getPurchases_ID() + "has been deleted");
			pur.getItems().remove(pu);
			pur.refresh();
			id_text.clear();
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();
			price_text.clear();
			break;

		case "Return":

			Return re = ret.getSelectionModel().getSelectedItem();

			if (re == null) {

				to_show_Alert.Error_Alert("erorrr",
						"you dont seletect any return to delete it please select one to delete it first");
				return;
			}

			String SQL1 = "DELETE FROM ret_prod WHERE return_id = ?";

			try (Connection c = connectDB(); PreparedStatement p = c.prepareStatement(SQL1)) {

				p.setInt(1, Integer.parseInt(re.getReturn_id()));
				p.executeUpdate();

			} catch (Exception e) {

				to_show_Alert.Error_Alert("erorrr", e.getMessage());
				e.printStackTrace();
				return;
			}

			delete_return(re);
			to_show_Alert.Information_Alert("deleted", "the Return id " + re.getReturn_id() + "has been deleted");
			ret.getItems().remove(re);
			ret.refresh();
			id_text.clear();
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();
			price_text.clear();
			break;

		default:

			System.out.println("No entity selcted");
		}
	}

	private void delete_cus(Customer cus) {

		try {

			Connection c = connectDB();
			Statement stat = c.createStatement();

			String SQL = "DELETE FROM Customer WHERE customer_ID = " + cus.getCustomer_ID();
			stat.executeUpdate(SQL);

			System.out.println("Deleted Customer " + cus.getCustomer_ID() + " from database");

		} catch (Exception e) {

			System.out.println(e.getMessage());
		}

	}

	private void delete_prod(Product pr) {

		try {

			Connection c = connectDB();
			Statement stat = c.createStatement();

			String SQL = "DELETE FROM product WHERE product_ID = " + pr.getProduct_ID();
			stat.executeUpdate(SQL);

			System.out.println("Deleted Customer " + pr.getProduct_ID() + " from database");

		} catch (Exception e) {

			System.out.println(e.getMessage());
		}

	}

	private void delete_cat(Category ca) {

		try {

			Connection c = connectDB();
			Statement stat = c.createStatement();

			String SQL = "DELETE FROM category WHERE category_id = " + ca.getCategoy_ID();
			stat.executeUpdate(SQL);

			System.out.println("Deleted Category " + ca.getCategoy_ID() + " from database");

		} catch (Exception e) {

			System.out.println(e.getMessage());
		}

	}

	private void delete_sup(Supplier su) {

		try {

			Connection c = connectDB();
			Statement stat = c.createStatement();

			String SQL = "DELETE FROM Supplier WHERE Supplier_ID = " + su.getSupplier_ID();
			stat.executeUpdate(SQL);

			System.out.println("Deleted Category " + su.getSupplier_ID() + " from database");

		} catch (Exception e) {

			System.out.println(e.getMessage());
		}

	}

	private void delete_emp(employee em) {

		try {

			Connection c = connectDB();
			Statement stat = c.createStatement();

			String SQL = "DELETE FROM Employee WHERE Employee_ID = " + em.getEmp_ID();
			stat.executeUpdate(SQL);

			System.out.println("Deleted Employee " + em.getEmp_ID() + " from database");
			id_text.setEditable(true);
			id_text.clear();
			name_text.clear();
			phone_text.clear();
			address_text.clear();

		} catch (Exception e) {

			System.out.println(e.getMessage());
		}

	}

	private void delete_inv(Invoices in) {

		try {

			Connection c = connectDB();
			Statement stat = c.createStatement();

			String SQL = "DELETE FROM Invoices WHERE Invoices_ID = " + in.getInvoices_ID();
			stat.executeUpdate(SQL);

			System.out.println("Deleted Invoices " + in.getInvoices_ID() + " from database");
			id_text.setEditable(true);
			id_text.clear();
			name_text.clear();
			phone_text.clear();
			address_text.clear();

		} catch (Exception e) {

			System.out.println(e.getMessage());
		}

	}

	private void delete_ord(Order ord) {

		try {

			Connection c = connectDB();
			Statement stat = c.createStatement();

			String SQL = "DELETE FROM orders WHERE order_id = " + ord.getOrder_ID();
			stat.executeUpdate(SQL);

			System.out.println("Deleted Order " + ord.getOrder_ID() + " from database");
			id_text.setEditable(true);
			id_text.clear();
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();
			price_text.clear();

		} catch (Exception e) {

			System.out.println(e.getMessage());
		}

	}

	private void delete_dis(Discount di) {

		try {

			Connection c = connectDB();
			Statement stat = c.createStatement();

			String SQL = "DELETE FROM discount WHERE Discoutn_ID = " + di.getDiscount_id();
			stat.executeUpdate(SQL);

			System.out.println("Deleted Discount " + di.getDiscount_id() + " from database");
			id_text.setEditable(true);
			id_text.clear();
			name_text.clear();
			phone_text.clear();
			address_text.clear();

		} catch (Exception e) {

			System.out.println(e.getMessage());
		}

	}

	private void delete_shop(Shop sh) {

		try {

			Connection c = connectDB();
			Statement stat = c.createStatement();

			String SQL = "DELETE FROM shop WHERE shop_id = " + sh.getShop_ID();
			stat.executeUpdate(SQL);

			System.out.println("Deleted Shop " + sh.getShop_ID() + " from database");
			id_text.setEditable(true);
			id_text.clear();
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();

		} catch (Exception e) {

			System.out.println(e.getMessage());
		}

	}

	private void delete_warh(Warehouse wa) {

		try {

			Connection c = connectDB();
			Statement stat = c.createStatement();

			String SQL = "DELETE FROM Warehouse WHERE warehouse_id = " + wa.getWarehouse_ID();
			stat.executeUpdate(SQL);

			System.out.println("Deleted Warehouse " + wa.getWarehouse_ID() + " from database");
			id_text.setEditable(true);
			id_text.clear();
			name_text.clear();
			phone_text.clear();
			address_text.clear();

		} catch (Exception e) {

			System.out.println(e.getMessage());
		}

	}

	private void delete_stock(Stock s) {
		String SQL = "DELETE FROM stock WHERE warehouse_id = ? AND product_id = ?";

		try (Connection c = connectDB(); PreparedStatement p = c.prepareStatement(SQL)) {

			p.setInt(1, Integer.parseInt(s.getWarehouse_id()));
			p.setInt(2, Integer.parseInt(s.getProduct_id()));

			p.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void delete_pur(Purchases pu) {

		try {

			Connection c = connectDB();
			Statement stat = c.createStatement();

			String SQL = "DELETE FROM Purchases WHERE purchases_ID = " + pu.getPurchases_ID();
			stat.executeUpdate(SQL);

			System.out.println("Deleted Purchaces " + pu.getPurchases_ID() + " from database");
			id_text.setEditable(true);
			id_text.clear();
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();

		} catch (Exception e) {

			System.out.println(e.getMessage());
		}

	}

	private void delete_return(Return re) {

		try {

			Connection c = connectDB();
			Statement stat = c.createStatement();

			String SQL = "DELETE FROM Return_in WHERE Return_ID = " + re.getReturn_id();
			stat.executeUpdate(SQL);

			System.out.println("Deleted Return " + re.getReturn_id() + " from database");
			id_text.setEditable(true);
			id_text.clear();
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();

		} catch (Exception e) {

			System.out.println(e.getMessage());
		}

	}

	@FXML
	void Update_function() {

		switch (entity_name.getText()) {

		case "Customer":

			Customer sel = cus.getSelectionModel().getSelectedItem();

			if (sel == null) {

				return;
			}

			if (name_text.getText().isEmpty() && address_text.getText().isEmpty() && phone_text.getText().isEmpty()
					&& email_text.getText().isEmpty()) {

				to_show_Alert.Error_Alert("errrorr",
						"the failed are empty there is no feiald to update please fill it and try again");
				return;
			}

			if (!name_text.getText().isEmpty()) {

				sel.setCustomer_name(name_text.getText());
			}

			if (!phone_text.getText().isEmpty()) {

				String phone_number = phone_text.getText().trim();

				if (!check_if_Digit(phone_number)) {

					to_show_Alert.Error_Alert("errrrorr", "the phone number must contain only numbers");
					return;
				}

				sel.setCustomer_phone(phone_number);
			}

			if (!address_text.getText().isEmpty()) {

				sel.setCustomer_address(address_text.getText().trim());
			}

			if (!email_text.getText().isEmpty()) {

				String cus_eamil = email_text.getText().trim();

				if (!check_coorect_email(cus_eamil)) {

					to_show_Alert.Error_Alert("errrorr", "the email have a problem please check it again");
					return;
				}

				sel.setCustomer_email(email_text.getText());
			}

			updatecus(sel);
			to_show_Alert.Information_Alert("updated", "the Customer has been updated successfully");
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();
			cus.refresh();
			break;

		case "Product":

			Product pr = prod.getSelectionModel().getSelectedItem();

			if (pr == null) {

				return;
			}

			if (name_text.getText().isEmpty() && address_text.getText().isEmpty() && phone_text.getText().isEmpty()
					&& email_text.getText().isEmpty()) {

				to_show_Alert.Error_Alert("errroorr",
						"the failed are empty there is no feiald to update please fill it and try again");
				return;

			}

			if (!email_text.getText().isEmpty()) {

				String new_CatID = email_text.getText().trim();

				if (!check_if_Digit(new_CatID)) {

					to_show_Alert.Error_Alert("errorror", "the Category ID must be number only");
					return;
				}

				if (!check_fk("category", "category_id", new_CatID)) {

					to_show_Alert.Error_Alert("erroorr",
							"the Category ID you want to update it is not exist please add it and try again");
					return;
				}

				pr.setCategory_ID(email_text.getText());

			}

			if (!name_text.getText().isEmpty()) {

				pr.setProduct_name(name_text.getText());
			}

			if (!phone_text.getText().isEmpty()) {

				if (!check_if_Digit(phone_text.getText())) {

					to_show_Alert.Error_Alert("erroorr", "the new quantity should be only numbers");
					return;
				}

				pr.setProduct_quantity(phone_text.getText().trim());
			}

			if (!address_text.getText().isEmpty()) {

				if (!check_if_Digit(address_text.getText().trim())) {

					to_show_Alert.Error_Alert("errrorr", "the new price should be only number");
					return;
				}

				pr.setProduct_price(address_text.getText().trim());
			}

			updateprod(pr);
			loadCategoryDistribution();
			loadTopProduct();
			to_show_Alert.Information_Alert("updated", "the product has been updated successfully");
			prod.refresh();
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();
			break;

		case "Category":

			Category ca = cat.getSelectionModel().getSelectedItem();

			if (ca == null) {

				return;
			}

			if (is_null_or_empty(name_text.getText().trim()) || is_null_or_empty(phone_text.getText().trim())) {

				to_show_Alert.Error_Alert("errorrr", "the feilad you want to update it is empty please fill it first");
				return;
			}

			if (!name_text.getText().isEmpty()) {

				ca.setCategory_name(name_text.getText());
			}

			if (!phone_text.getText().isEmpty()) {

				ca.setCategory_description(phone_text.getText());

			}

			updatecat(ca);
			to_show_Alert.Information_Alert("updated", "the Category has been updated successfully");
			cat.refresh();
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();
			break;

		case "Supplier":

			Supplier su = sup.getSelectionModel().getSelectedItem();

			if (su == null) {

				return;
			}

			if (is_null_or_empty(name_text.getText().trim()) || is_null_or_empty(phone_text.getText().trim())
					|| is_null_or_empty(address_text.getText().trim())) {

				to_show_Alert.Error_Alert("errrorr", "the feaild is empty please fill it and try again");
				return;

			}

			if (!name_text.getText().isEmpty()) {

				su.setSupplier_name(name_text.getText());
			}

			if (!phone_text.getText().isEmpty()) {

				String new_phone = phone_text.getText().trim();

				if (!check_if_phone(new_phone)) {

					to_show_Alert.Error_Alert("errorr", "the phone number is wrong please update it");
					return;
				}

				su.setSupplier_phone(phone_text.getText());

			}

			if (!address_text.getText().isEmpty()) {

				su.setSupplier_address(address_text.getText());
			}

			updatesup(su);
			to_show_Alert.Information_Alert("updated", "the Supplier has been updated successfully");
			sup.refresh();
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();
			break;

		case "Employee":

			employee em = emp.getSelectionModel().getSelectedItem();

			if (em == null) {

				return;
			}

			if (is_null_or_empty(name_text.getText().trim()) || is_null_or_empty(phone_text.getText().trim())
					|| is_null_or_empty(address_text.getText().trim())) {

				to_show_Alert.Error_Alert("errrrorrr", "the feaild is empty please select an employee to update it");
				return;
			}

			if (!name_text.getText().isEmpty()) {

				em.setName(name_text.getText());
			}

			if (!phone_text.getText().isEmpty()) {

				String new_salary = phone_text.getText().trim();

				if (!check_if_Digit(new_salary)) {

					to_show_Alert.Error_Alert("errorr", "the new salary must be only numbers");
					return;
				}

				em.setSalary(phone_text.getText());

			}

			if (!address_text.getText().isEmpty()) {

				em.setPostion(address_text.getText());
			}

			updateemp(em);
			to_show_Alert.Information_Alert("updated", "the Employee has been updated successfully");
			emp.refresh();
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();
			break;

		case "Invoices":

			Invoices in = inv.getSelectionModel().getSelectedItem();

			if (in == null) {
				to_show_Alert.Error_Alert("errorrr",
						"you dont select any invoices to update it please select one to update it");
				return;
			}

			if (is_null_or_empty(name_text.getText()) || is_null_or_empty(phone_text.getText())
					|| is_null_or_empty(address_text.getText())) {

				to_show_Alert.Error_Alert("errorrr", "the feaild is empty please fill it again");
				return;
			}

			if (!name_text.getText().isEmpty()) {

				if (!check_if_Digit(name_text.getText())) {

					to_show_Alert.Error_Alert("errorrr", "the order id must be only number please change it");
					return;
				}

				if (!check_fk("orders", "order_id", name_text.getText())) {

					to_show_Alert.Error_Alert("errrorr",
							"we dont found this order id you want to update it please add it first");
					return;
				}

				in.setOrder_ID(name_text.getText());
			}

			if (!phone_text.getText().isEmpty()) {

				in.setInvoices_Date(phone_text.getText());

			}

			if (!address_text.getText().isEmpty()) {

				if (!check_if_Digit(address_text.getText())) {

					to_show_Alert.Error_Alert("errorrr",
							"the total amount of the invoices must be only number please change it");
					return;
				}

				in.setInvoices_Total_Amount(address_text.getText());
			}

			updateinv(in);
			loadTotalRevenue();
			to_show_Alert.Information_Alert("updated", "the Invoices has been updated successfully");
			inv.refresh();
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			break;

		case "Order":

			Order ord = or.getSelectionModel().getSelectedItem();

			if (ord == null) {

				return;
			}

			if (is_null_or_empty(name_text.getText().trim()) || is_null_or_empty(phone_text.getText().trim())
					|| is_null_or_empty(address_text.getText().trim())
					|| is_null_or_empty(email_text.getText().trim())) {

				to_show_Alert.Error_Alert("errorrr", "the fealid is empry please fill it and check it again");
				return;

			}

			if (!name_text.getText().isEmpty()) {

				ord.setOrder_date(name_text.getText());
			}

			if (!phone_text.getText().isEmpty()) {

				String new_price = phone_text.getText().trim();
				if (!check_if_Digit(new_price)) {

					to_show_Alert.Error_Alert("errorrr", "the price of the order must be just numbers");
					return;
				}

				ord.setTotal_price(phone_text.getText());

			}

			if (!address_text.getText().isEmpty()) {

				String cus_id = address_text.getText().trim();

				if (!check_if_Digit(cus_id)) {
					to_show_Alert.Error_Alert("error", "Customer ID must be numbers only");
					return;
				}
				if (!check_fk("Customer", "customer_ID", cus_id)) {
					to_show_Alert.Error_Alert("errorrrr",
							"the Customer ID not exist please add it and try later or selecct one exist");
					return;
				}
				ord.setCustomer_ID(cus_id);
			}

			if (!email_text.getText().isEmpty()) {

				String emp_id = email_text.getText().trim();

				if (!check_if_Digit(emp_id)) {
					to_show_Alert.Error_Alert("errorrr", "Employee ID must be numbers only");
					return;
				}
				if (!check_fk("Employee", "Employee_ID", emp_id)) {
					to_show_Alert.Error_Alert("errorrrr",
							"the Employee ID not exist please add it and try later or selecct one exist");
					return;
				}
				ord.setEmployee_ID(emp_id);
			}

			updateord(ord);
			loadDashboardCharts();
			loadTotalRevenue();
			to_show_Alert.Information_Alert("updated", "the Order has been updated successfully");
			or.refresh();
			id_text.clear();
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();
			break;

		case "Discount":

			Discount di = dis.getSelectionModel().getSelectedItem();

			if (di == null) {
				to_show_Alert.Error_Alert("errorrrr",
						"you not select any discount to update it please select one first");
				return;
			}

			if (is_null_or_empty(name_text.getText()) || is_null_or_empty(phone_text.getText())
					|| is_null_or_empty(address_text.getText())) {

				to_show_Alert.Error_Alert("errrorr", "the feaild must be not empty please fill it first and try again");
				return;
			}

			if (!name_text.getText().isEmpty()) {

				di.setDiscount_type(name_text.getText());
			}

			if (!phone_text.getText().isEmpty()) {

				if (!check_if_Digit(phone_text.getText())) {

					to_show_Alert.Error_Alert("errorrr", "the discount value must be numbers only");
					return;
				}

				di.setDiscount_value(phone_text.getText());

			}

			if (!address_text.getText().isEmpty()) {

				if (!check_if_Digit(address_text.getText())) {

					to_show_Alert.Error_Alert("errorrr", "the product id must be only numbers");
					return;
				}

				if (!check_fk("Product", "product_ID", address_text.getText().trim())) {

					to_show_Alert.Error_Alert("errorrr",
							"the product id you want to update to it is not exist please add it and try later");
					return;
				}

				di.setProduct_id(address_text.getText());
			}

			updatedis(di);
			to_show_Alert.Information_Alert("updated", "the Discount has been updated successfully");
			dis.refresh();
			id_text.clear();
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();
			break;

		case "Shop":

			Shop sh = sho.getSelectionModel().getSelectedItem();

			if (sh == null) {

				return;
			}

			if (is_null_or_empty(name_text.getText().trim()) || is_null_or_empty(phone_text.getText().trim())
					|| is_null_or_empty(address_text.getText().trim())
					|| is_null_or_empty(email_text.getText().trim())) {

				to_show_Alert.Error_Alert("errorrr", "the feaild is empty please fill it and try again");
				return;
			}

			if (!name_text.getText().isEmpty()) {

				sh.setShop_name(name_text.getText().trim());
			}

			if (!phone_text.getText().isEmpty()) {

				sh.setShop_address(phone_text.getText().trim());

			}

			if (!address_text.getText().isEmpty()) {

				String new_emp = address_text.getText().trim();

				if (!check_if_Digit(new_emp)) {

					to_show_Alert.Error_Alert("errrorr", "the employee id must just contain numbers");
					return;
				}

				if (!check_fk("Employee", "Employee_ID", new_emp)) {

					to_show_Alert.Error_Alert("errrorrr",
							"the employee id you want to insert to it is not exist please add it and try later or select one found");
					return;
				}

				sh.setEmployee_ID(address_text.getText());
			}

			if (!email_text.getText().isEmpty()) {

				String new_sup = email_text.getText().trim();

				if (!check_if_Digit(new_sup)) {

					to_show_Alert.Error_Alert("errorrr", "the supplier id must contain only numbers");
					return;
				}

				if (!check_fk("Supplier", "Supplier_ID", new_sup)) {

					to_show_Alert.Error_Alert("errrrorrr",
							"the supplier id is not exixst please add it and try later or select one exist");
					return;
				}

				sh.setSupplier_ID(email_text.getText());
			}

			updateshop(sh);
			to_show_Alert.Information_Alert("updated", "the Shop has been updated successfully");
			sho.refresh();
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();
			break;

		case "Warehouse":

			Warehouse wa = war.getSelectionModel().getSelectedItem();

			if (wa == null) {
				to_show_Alert.Error_Alert("errorrr", "please select a warehuse to update it");
				return;
			}

			if (is_null_or_empty(name_text.getText()) || is_null_or_empty(phone_text.getText())) {
				to_show_Alert.Error_Alert("errrorr", "the feaild is empty please fill it and try again");
				return;
			}

			if (!name_text.getText().isEmpty()) {
				wa.setWarehouse_name(name_text.getText());
			}

			if (!phone_text.getText().isEmpty()) {
				wa.setWarehouse_location(phone_text.getText());
			}

			updatewarh(wa);
			to_show_Alert.Information_Alert("updated", "the Warehouse has been updated successfully");
			war.refresh();

			id_text.clear();
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();
			break;
		case "Stock":

			Stock selS = sto.getSelectionModel().getSelectedItem();
			if (selS == null)
				return;

			if (!is_null_or_empty(name_text.getText())) {
				if (!check_if_Digit(name_text.getText())
						|| !check_fk("Product", "product_ID", name_text.getText().trim())) {
					to_show_Alert.Error_Alert("error", "invalid product id");
					return;
				}
				selS.setProduct_id(name_text.getText().trim());
			}

			if (!is_null_or_empty(phone_text.getText())) {
				if (!check_if_Digit(phone_text.getText())
						|| !check_fk("Warehouse", "warehouse_id", phone_text.getText().trim())) {
					to_show_Alert.Error_Alert("error", "invalid warehouse id");
					return;
				}
				selS.setWarehouse_id(phone_text.getText().trim());
			}

			if (!is_null_or_empty(address_text.getText())) {
				if (!check_if_Digit(address_text.getText())) {
					to_show_Alert.Error_Alert("error", "quantity must be number");
					return;
				}
				selS.setQuantity(address_text.getText().trim());
			}

			if (!is_null_or_empty(email_text.getText())) {
				selS.setLast_update(email_text.getText().trim());
			}

			updatestock(selS);
			to_show_Alert.Information_Alert("updated", "Stock updated successfully");
			sto.refresh();
			break;
		case "Purchases":

			Purchases pu = pur.getSelectionModel().getSelectedItem();

			if (pu == null) {
				to_show_Alert.Error_Alert("errrorrr", "you dont select a purchases pleaase select one first");
				return;
			}

			if (is_null_or_empty(name_text.getText()) || is_null_or_empty(phone_text.getText())
					|| is_null_or_empty(address_text.getText()) || is_null_or_empty(email_text.getText())) {

				to_show_Alert.Error_Alert("errorrr", "the feiald is empty please fill it first and try later");
				return;
			}

			if (!name_text.getText().isEmpty()) {

				if (!check_if_Digit(name_text.getText())) {

					to_show_Alert.Error_Alert("errorrr", "the supplier id must be numbers obly");
					return;
				}

				if (!check_fk("Supplier", "Supplier_ID", name_text.getText().trim())) {

					to_show_Alert.Error_Alert("errorr",
							"the supplier id you want to insert to it is not found please add it first");
					return;
				}

				pu.setSupplier_ID(name_text.getText());
			}

			if (!phone_text.getText().isEmpty()) {

				if (!check_if_Digit(phone_text.getText())) {

					to_show_Alert.Error_Alert("errorrr", "the supplier id must be numbers obly");
					return;
				}

				if (!check_fk("Product", "product_ID", phone_text.getText().trim())) {

					to_show_Alert.Error_Alert("errorr",
							"the product id you want to insert to it is not found please add it first");
					return;
				}

				pu.setProduct_ID(phone_text.getText());

			}

			if (!address_text.getText().isEmpty()) {

				if (!check_if_Digit(address_text.getText())) {

					to_show_Alert.Error_Alert("errorrr", "the quanity must be numbers only");
					return;
				}

				pu.setQuantity(address_text.getText());
			}

			if (!email_text.getText().isEmpty()) {

				pu.setDate(email_text.getText());
			}

			updatepur(pu);
			to_show_Alert.Information_Alert("updated", "the Purchaces has been updated successfully");
			pur.refresh();
			id_text.clear();
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();
			break;

		case "Return":

			Return re = ret.getSelectionModel().getSelectedItem();

			if (re == null) {
				to_show_Alert.Error_Alert("errorrr", "you dont seletc any row please select one to update it");
				return;
			}

			if (is_null_or_empty(name_text.getText()) || is_null_or_empty(phone_text.getText())) {

				to_show_Alert.Error_Alert("errorrr", "the feaild is empty please try again after  filling it");
				return;
			}

			if (!name_text.getText().isEmpty()) {

				if (!check_if_Digit(name_text.getText().trim())) {

					to_show_Alert.Error_Alert("erorrr", "the order id must be numbers only");
					return;
				}

				if (!check_fk("orders", "order_id", name_text.getText().trim())) {

					to_show_Alert.Error_Alert("errorrr",
							"the order id you want to insert is not exist please add it and try again later");
					return;
				}

				re.setOrder_id(name_text.getText());
			}

			if (!phone_text.getText().isEmpty()) {

				re.setReturn_reason(phone_text.getText());

			}

			updatereturn(re);
			to_show_Alert.Information_Alert("updated", "the Return has been updated successfully");
			ret.refresh();
			id_text.clear();
			name_text.clear();
			phone_text.clear();
			address_text.clear();
			email_text.clear();
			break;

		default:

			System.out.println("No entity selcted");
		}
	}

	private void updatecus(Customer cus) {

		String SQL = "UPDATE Customer SET name=?, address=?, phone=?, email=? WHERE customer_ID=?";

		try (Connection c = connectDB(); PreparedStatement p = c.prepareStatement(SQL)) {

			p.setString(1, cus.getCustomer_name());
			p.setString(2, cus.getCustomer_address());
			p.setString(3, cus.getCustomer_phone());
			p.setString(4, cus.getCustomer_email());
			p.setInt(5, Integer.parseInt(cus.getCustomer_ID()));

			int q = p.executeUpdate();

			if (q == 0) {

				to_show_Alert.Error_Alert("errrorr", "the Customer ID you want to updated it not found");
				return;
			}

			to_show_Alert.Information_Alert("Updated", "the customer " + cus.getCustomer_ID() + "has been updated");

		} catch (Exception e) {

			to_show_Alert.Error_Alert("errror",
					"the custmoer you want to update it have a problem please check it again");
			e.printStackTrace();
		}

	}

	private void updateprod(Product pr) {

		String SQL = "UPDATE Product SET price=?, category_id=?, prod_name=?, quantity=? WHERE product_ID=?";

		try (Connection c = connectDB(); PreparedStatement p = c.prepareStatement(SQL)) {

			p.setInt(1, Integer.parseInt(pr.getProduct_price()));
			p.setInt(2, Integer.parseInt(pr.getCategory_ID()));
			p.setString(3, pr.getProduct_name());
			p.setInt(4, Integer.parseInt(pr.getProduct_quantity()));
			p.setInt(5, Integer.parseInt(pr.getProduct_ID()));

			int q = p.executeUpdate();

			if (q == 0) {

				to_show_Alert.Error_Alert("errrorr", "the Product ID you want to update it is not found");
				return;
			} else {

				to_show_Alert.Information_Alert("updated", "the product " + pr.getProduct_ID() + "has been updated ");
				id_text.clear();
				name_text.clear();
				phone_text.clear();
				address_text.clear();
				email_text.clear();
			}

		} catch (Exception e) {

			to_show_Alert.Error_Alert("errrorr", "the product you want to update has a problem please check it again");
			e.printStackTrace();
		}

	}

	private void updatecat(Category ca) {

		String SQL = "UPDATE category SET cate_name=?, cate_description=? WHERE category_id=?";

		try (Connection c = connectDB(); PreparedStatement p = c.prepareStatement(SQL)) {

			p.setString(1, ca.getCategory_name());
			p.setString(2, ca.getCategory_description());
			p.setInt(3, Integer.parseInt(ca.getCategoy_ID()));

			int q = p.executeUpdate();

			if (q == 0) {

				to_show_Alert.Error_Alert("eorrror",
						"the category Id you want to update it is not found or selected please select it and try later");
				return;
			}

		} catch (Exception e) {

			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

	private void updatesup(Supplier su) {

		String SQL = "UPDATE Supplier SET name=?, phone=?, address=? WHERE Supplier_ID=?";

		try (Connection c = connectDB(); PreparedStatement p = c.prepareStatement(SQL)) {

			p.setString(1, su.getSupplier_name());
			p.setString(2, su.getSupplier_phone());
			p.setString(3, su.getSupplier_address());
			p.setInt(4, Integer.parseInt(su.getSupplier_ID()));

			int q = p.executeUpdate();

			if (q == 0) {

				to_show_Alert.Error_Alert("errorrr", "the supplier id you want is not exist please cheack again");
				return;
			}

		} catch (Exception e) {

			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

	private void updateemp(employee em) {

		String SQL = "UPDATE Employee SET Name=?, Salary=?, Position=? WHERE Employee_ID=?";

		try (Connection c = connectDB(); PreparedStatement p = c.prepareStatement(SQL)) {

			p.setString(1, em.getName());
			p.setInt(2, Integer.parseInt(em.getSalary()));
			p.setString(3, em.getPostion());
			p.setInt(4, Integer.parseInt(em.getEmp_ID()));

			int q = p.executeUpdate();

			if (q == 0) {

				to_show_Alert.Error_Alert("errrrorr", "the employee ID is not exist please add it first");
				return;
			}

		} catch (Exception e) {
			to_show_Alert.Error_Alert("errrorr",
					"you have an error in the employee you want to add it please check it again");
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

	private void updateinv(Invoices in) {

		String SQL = "UPDATE Invoices SET in_date=?, total_amount=?, order_id=? WHERE Invoices_ID=?";

		try (Connection c = connectDB(); PreparedStatement p = c.prepareStatement(SQL)) {

			p.setString(1, in.getInvoices_Date());
			p.setString(2, in.getInvoices_Total_Amount());
			p.setInt(3, Integer.parseInt(in.getOrder_ID()));
			p.setInt(4, Integer.parseInt(in.getInvoices_ID()));

			int q = p.executeUpdate();

			if (q == 0) {

				to_show_Alert.Error_Alert("errorrr",
						"the invoices id you want is not found please add it first then try again");
			}

		} catch (Exception e) {

			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

	private void updateord(Order ord) {

		String SQL = "UPDATE orders SET order_date=?, total_price=?, customer_Id=?, employee_id=? WHERE order_id=?";

		try (Connection c = connectDB(); PreparedStatement p = c.prepareStatement(SQL)) {

			p.setString(1, ord.getOrder_date());
			p.setInt(2, Integer.parseInt(ord.getTotal_price()));
			p.setInt(3, Integer.parseInt(ord.getCustomer_ID()));
			p.setInt(4, Integer.parseInt(ord.getEmployee_ID()));
			p.setInt(5, Integer.parseInt(ord.getOrder_ID()));

			int q = p.executeUpdate();

			if (q == 0) {

				to_show_Alert.Error_Alert("errrorr", "the order id is not found pleas add it and try again");
				return;
			}

		} catch (Exception e) {

			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

	private void updatedis(Discount di) {

		String SQL = "UPDATE discount SET dis_type=?, dis_value=?, product_id=? WHERE Discoutn_ID=?";

		try (Connection c = connectDB(); PreparedStatement p = c.prepareStatement(SQL)) {

			p.setString(1, di.getDiscount_type());
			p.setInt(2, Integer.parseInt(di.getDiscount_value()));
			p.setInt(3, Integer.parseInt(di.getProduct_id()));
			p.setInt(4, Integer.parseInt(di.getDiscount_id()));

			int q = p.executeUpdate();

			if (q == 0) {

				to_show_Alert.Error_Alert("errorr", "the discount is not found please select one to update it");
			}

		} catch (Exception e) {

			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

	private void updateshop(Shop sh) {

		String SQL = "UPDATE shop SET shop_name=?, shop_address=?, employee_id=?, supplier_id=? WHERE shop_id=?";

		try (Connection c = connectDB(); PreparedStatement p = c.prepareStatement(SQL)) {

			p.setString(1, sh.getShop_name());
			p.setString(2, sh.getShop_address());
			p.setInt(3, Integer.parseInt(sh.getEmployee_ID()));
			p.setInt(4, Integer.parseInt(sh.getSupplier_ID()));
			p.setInt(5, Integer.parseInt(sh.getShop_ID()));

			int q = p.executeUpdate();

			if (q == 0) {

				to_show_Alert.Error_Alert("errorrr", "the shop id is not exist");
			}

		} catch (Exception e) {
			to_show_Alert.Error_Alert("errrorr", e.getMessage());
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

	private void updatewarh(Warehouse wa) {

		String SQL = "UPDATE Warehouse SET war_name=?, location=? WHERE warehouse_id=?";

		try (Connection c = connectDB(); PreparedStatement p = c.prepareStatement(SQL)) {

			p.setString(1, wa.getWarehouse_name());
			p.setString(2, wa.getWarehouse_location());
			p.setInt(3, Integer.parseInt(wa.getWarehouse_ID()));

			int q = p.executeUpdate();

			if (q == 0) {

				to_show_Alert.Error_Alert("errrorr", "the warehouse ID you want is not exixts");
			}

		} catch (Exception e) {

			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

	private void updatestock(Stock s) {

		String SQL = "UPDATE stock SET quantity = ? " + "WHERE warehouse_id = ? AND product_id = ?";

		try (Connection c = connectDB(); PreparedStatement p = c.prepareStatement(SQL)) {

			p.setInt(1, Integer.parseInt(s.getQuantity()));
			p.setInt(2, Integer.parseInt(s.getWarehouse_id()));
			p.setInt(3, Integer.parseInt(s.getProduct_id()));

			int q = p.executeUpdate();
			if (q == 0) {
				to_show_Alert.Error_Alert("error", "Stock row not found to update");
				return;
			}

		} catch (Exception e) {
			to_show_Alert.Error_Alert("error", e.getMessage());
			e.printStackTrace();
		}
	}

	private void updatepur(Purchases pu) {

		String SQL = "UPDATE Purchases SET supplier_id=?, product_id=?, quantity=?, p_date=? WHERE purchases_ID=?";

		try (Connection c = connectDB(); PreparedStatement p = c.prepareStatement(SQL)) {

			p.setInt(1, Integer.parseInt(pu.getSupplier_ID()));
			p.setInt(2, Integer.parseInt(pu.getProduct_ID()));
			p.setInt(3, Integer.parseInt(pu.getQuantity()));
			p.setString(4, pu.getDate());
			p.setInt(5, Integer.parseInt(pu.getPurchases_ID()));

			int q = p.executeUpdate();

			if (q == 0) {

				to_show_Alert.Error_Alert("errorrr", "the Purchase  id you want is not found");
			}

		} catch (Exception e) {

			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

	private void updatereturn(Return re) {

		String SQL = "UPDATE Return_in SET order_id=?, reason=? WHERE Return_ID=?";

		try (Connection c = connectDB(); PreparedStatement p = c.prepareStatement(SQL)) {

			p.setInt(1, Integer.parseInt(re.getOrder_id()));
			p.setString(2, re.getReturn_reason());
			p.setInt(3, Integer.parseInt(re.getReturn_id()));

			int q = p.executeUpdate();

			if (q == 0) {

				to_show_Alert.Error_Alert("errorr", "the Return ID is not exist pleaas add it first then try again");
			}

		} catch (Exception e) {

			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

	@FXML
	void search_click() {

		switch (entity_name.getText()) {

		case "Customer":

			String cus_id_or_name = search_fa.getText().toLowerCase().trim();

			if (cus_id_or_name.isEmpty() == true) {

				cus.setItems(cusob);
				to_show_Alert.Information_Alert("information",
						"we dont find the Customer you want we show all the data");
				return;
			}

			ObservableList<Customer> found = FXCollections.observableArrayList();

			for (int i = 0; i < cusar.size(); i++) {

				Customer c = cusar.get(i);

				if (c.getCustomer_ID().toLowerCase().contains(cus_id_or_name)
						|| c.getCustomer_name().toLowerCase().contains(cus_id_or_name)) {

					found.add(c);
				}
			}

			to_show_Alert.Information_Alert("founded", "We found the Customer you want to find");
			cus.setItems(found);

			break;

		case "Product":

			String prod_id_or_name = search_fa.getText().toLowerCase().trim();

			if (prod_id_or_name.isEmpty() == true) {

				prod.setItems(prodob);
				to_show_Alert.Information_Alert("information",
						"we dont find the Product you want so we show all the data");
				return;
			}

			ObservableList<Product> find = FXCollections.observableArrayList();

			for (int i = 0; i < prodar.size(); i++) {

				Product p = prodar.get(i);

				if (p.getProduct_ID().toLowerCase().contains(prod_id_or_name)
						|| p.getProduct_name().toLowerCase().contains(prod_id_or_name)) {

					find.add(p);
				}
			}

			to_show_Alert.Information_Alert("founded", "We found the products you want to find");
			prod.setItems(find);
			break;

		case "Category":

			String cat_id_or_name = search_fa.getText().toLowerCase().trim();

			if (cat_id_or_name.isEmpty() == true) {

				cat.setItems(catob);
				to_show_Alert.Information_Alert("information",
						"we dont find the Category you want so we show all the data");
				return;
			}

			ObservableList<Category> fin = FXCollections.observableArrayList();

			for (int i = 0; i < catar.size(); i++) {

				Category c = catar.get(i);

				if (c.getCategoy_ID().toLowerCase().contains(cat_id_or_name)
						|| c.getCategory_name().toLowerCase().contains(cat_id_or_name)) {

					fin.add(c);
				}
			}

			to_show_Alert.Information_Alert("founded", "We found the category you want to find");
			cat.setItems(fin);
			break;

		case "Supplier":

			String sup_id_or_name = search_fa.getText().toLowerCase().trim();

			if (sup_id_or_name.isEmpty() == true) {

				sup.setItems(supob);
				to_show_Alert.Information_Alert("information",
						"we dont find the Supplier you want so we show all the data");
				return;
			}

			ObservableList<Supplier> fi = FXCollections.observableArrayList();

			for (int i = 0; i < supar.size(); i++) {

				Supplier s = supar.get(i);

				if (s.getSupplier_ID().toLowerCase().contains(sup_id_or_name)
						|| s.getSupplier_name().toLowerCase().contains(sup_id_or_name)) {

					fi.add(s);
				}
			}

			to_show_Alert.Information_Alert("founded", "We found the Supplier you want to find");
			sup.setItems(fi);
			break;

		case "Employee":

			String emp_id_or_name = search_fa.getText().toLowerCase().trim();

			if (emp_id_or_name.isEmpty() == true) {

				emp.setItems(empob);
				to_show_Alert.Information_Alert("information",
						"we dont find the Employee you want so we show all the data");
				return;
			}

			ObservableList<employee> f = FXCollections.observableArrayList();

			for (int i = 0; i < empar.size(); i++) {

				employee e = empar.get(i);

				if (e.getEmp_ID().toLowerCase().contains(emp_id_or_name)
						|| e.getName().toLowerCase().contains(emp_id_or_name)) {

					f.add(e);
				}
			}

			to_show_Alert.Information_Alert("founded", "We found the Employee you want to find");
			emp.setItems(f);
			break;

		case "Invoices":

			String inv_id_or_name = search_fa.getText().toLowerCase().trim();

			if (inv_id_or_name.isEmpty() == true) {

				inv.setItems(invob);
				to_show_Alert.Information_Alert("information",
						"we dont find the Invoices you want so we show all the data");
				return;
			}

			ObservableList<Invoices> in = FXCollections.observableArrayList();

			for (int i = 0; i < invar.size(); i++) {

				Invoices inv = invar.get(i);

				if (inv.getInvoices_ID().toLowerCase().contains(inv_id_or_name)) {

					in.add(inv);
				}
			}

			to_show_Alert.Information_Alert("founded", "We found the Invoices you want to find");
			inv.setItems(in);
			break;

		case "Order":

			String ord_id_or_name = search_fa.getText().toLowerCase().trim();

			if (ord_id_or_name.isEmpty() == true) {

				or.setItems(ordob);
				to_show_Alert.Information_Alert("information",
						"we dont find the Order you want so we show all the data");
				return;
			}

			ObservableList<Order> o = FXCollections.observableArrayList();

			for (int i = 0; i < ordar.size(); i++) {

				Order ord = ordar.get(i);

				if (ord.getOrder_ID().toLowerCase().contains(ord_id_or_name)) {

					o.add(ord);
				}
			}

			to_show_Alert.Information_Alert("founded", "We found the Order you want to find");
			or.setItems(o);
			break;

		case "Discount":

			String dis_id_or_name = search_fa.getText().toLowerCase().trim();

			if (dis_id_or_name.isEmpty() == true) {

				dis.setItems(disob);
				to_show_Alert.Information_Alert("information",
						"we dont find the Discount you want so we show all the data");
				return;
			}

			ObservableList<Discount> d = FXCollections.observableArrayList();

			for (int i = 0; i < disar.size(); i++) {

				Discount di = disar.get(i);

				if (di.getDiscount_id().toLowerCase().contains(dis_id_or_name)
						|| di.getDiscount_type().toLowerCase().contains(dis_id_or_name)
						|| di.getDiscount_value().toLowerCase().contains(dis_id_or_name)) {

					d.add(di);

				}
			}

			if (d.isEmpty()) {

				to_show_Alert.Error_Alert("erorrr", "we dont found the the discount you want");
				dis.setItems(disob);
				return;
			}

			to_show_Alert.Information_Alert("founded", "We found the Discount value you want to find");
			dis.setItems(d);
			break;

		case "Shop":

			String shop_id_or_name = search_fa.getText().toLowerCase().trim();

			if (shop_id_or_name.isEmpty() == true) {

				sho.setItems(shoob);
				to_show_Alert.Information_Alert("information",
						"we dont find the Shop you want so we show all the data");
				return;
			}

			ObservableList<Shop> s = FXCollections.observableArrayList();

			for (int i = 0; i < shoar.size(); i++) {

				Shop sh = shoar.get(i);

				if (sh.getShop_ID().toLowerCase().contains(shop_id_or_name)
						|| sh.getShop_name().toLowerCase().contains(shop_id_or_name)) {

					s.add(sh);

				}
			}

			if (s.isEmpty()) {

				to_show_Alert.Error_Alert("erorrr", "we dont find the Shop ID or name you want");
				sho.setItems(shoob);
				return;
			}

			to_show_Alert.Information_Alert("founded", "We found the Shop ID or name you want to find");
			sho.setItems(s);
			break;

		case "Warehouse":

			String war_id_or_name = search_fa.getText().toLowerCase().trim();

			if (war_id_or_name.isEmpty() == true) {

				war.setItems(warhob);
				to_show_Alert.Information_Alert("information",
						"we dont find the Warehouse you want so we show all the data");
				return;
			}

			ObservableList<Warehouse> w = FXCollections.observableArrayList();

			for (int i = 0; i < warhar.size(); i++) {

				Warehouse wa = warhar.get(i);

				if (wa.getWarehouse_ID().toLowerCase().contains(war_id_or_name)
						|| wa.getWarehouse_name().toLowerCase().contains(war_id_or_name)) {

					w.add(wa);

				}
			}

			to_show_Alert.Information_Alert("founded", "We found the Waregouse ID or name you want to find");
			war.setItems(w);
			break;
		case "Stock":

			String key = search_fa.getText().toLowerCase().trim();

			if (key.isEmpty()) {
				sto.setItems(stocob);
				to_show_Alert.Information_Alert("info", "showing all stocks");
				return;
			}

			ObservableList<Stock> foundS = FXCollections.observableArrayList();

			for (int i = 0; i < stocar.size(); i++) {
				Stock s1 = stocar.get(i);

				if ((s1.getProduct_id() != null && s1.getProduct_id().toLowerCase().contains(key))
						|| (s1.getWarehouse_id() != null && s1.getWarehouse_id().toLowerCase().contains(key))
						|| (s1.getQuantity() != null && s1.getQuantity().toLowerCase().contains(key))) {
					foundS.add(s1);
				}
			}

			sto.setItems(foundS);
			to_show_Alert.Information_Alert("found", "Stocks filtered");
			break;
		case "Purchases":

			String pur_id_or_name = search_fa.getText().toLowerCase().trim();

			if (pur_id_or_name.isEmpty() == true) {

				pur.setItems(purob);
				to_show_Alert.Information_Alert("information",
						"we dont find the Purchases you want so we show all the data");
				return;
			}

			ObservableList<Purchases> p = FXCollections.observableArrayList();

			for (int i = 0; i < purar.size(); i++) {

				Purchases pu = purar.get(i);

				if (pu.getPurchases_ID().toLowerCase().contains(pur_id_or_name)) {

					p.add(pu);

				}
			}

			if (p.isEmpty()) {

				to_show_Alert.Error_Alert("error", "we dont find the Purchases ID");
				pur.setItems(purob);
				return;
			}

			to_show_Alert.Information_Alert("founded", "We found the Purchases ID");
			pur.setItems(p);
			break;

		case "Return":

			String ret_id_or_name = search_fa.getText().toLowerCase().trim();

			if (ret_id_or_name.isEmpty() == true) {

				ret.setItems(retob);
				to_show_Alert.Information_Alert("information",
						"we dont find the Return you want so we show all the data");
				return;
			}

			ObservableList<Return> r = FXCollections.observableArrayList();

			for (int i = 0; i < retar.size(); i++) {

				Return ret = retar.get(i);

				if (ret.getReturn_id().toLowerCase().contains(ret_id_or_name)) {

					r.add(ret);

				}
			}

			if (r.isEmpty()) {

				to_show_Alert.Error_Alert("error", "we dont find the return ID");
				this.ret.setItems(retob);
				return;
			}

			to_show_Alert.Information_Alert("founded", "We found the return ID");
			ret.setItems(r);
			break;

		default:

			System.out.println("No entity selcted");
		}
	}

	public Connection connectDB() throws ClassNotFoundException, SQLException {

		Data_Base_Connection con = new Data_Base_Connection(URL, port, dbName, dbUsername, dbPassword);

		return con.connectDB();
	}

	private boolean is_null_or_empty(String str) {

		if (str == null || str.trim().isEmpty() == true) {

			return true;
		} else {

			return false;
		}

	}

	private boolean check_coorect_email(String em) {

		if (is_null_or_empty(em)) {

			return false;
		}

		return em.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
	}

	private boolean check_if_Digit(String str) {

		return str != null && str.matches("\\d+");

	}

	private boolean check_if_phone(String str) {

		return str != null && str.matches("\\d{7,10}");

	}

	private boolean check_fk(String table_view, String col, String check_id) {

		String sql = "SELECT 1 FROM " + table_view + " WHERE " + col + " = ? LIMIT 1";

		try (Connection c = connectDB(); PreparedStatement p = c.prepareStatement(sql)) {

			p.setInt(1, Integer.parseInt(check_id.trim()));

			try (ResultSet res = p.executeQuery()) {

				return res.next();
			}

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}

	}

	private void loadDashboardCharts() {
		loadMonthlySalesTrend(2026);
		loadCategoryDistribution();
	}

	private String monthName(int month) {
		return switch (month) {
		case 1 -> "Jan";
		case 2 -> "Feb";
		case 3 -> "Mar";
		case 4 -> "Apr";
		case 5 -> "May";
		case 6 -> "Jun";
		case 7 -> "Jul";
		case 8 -> "Aug";
		case 9 -> "Sep";
		case 10 -> "Oct";
		case 11 -> "Nov";
		case 12 -> "Dec";
		default -> String.valueOf(month);
		};
	}

	private void loadMonthlySalesTrend(int year) {
		if (salesLineChart == null)
			return;

		salesLineChart.getData().clear();

		String sql = "WITH RECURSIVE months AS ( " + "  SELECT 1 AS m "
				+ "  UNION ALL SELECT m+1 FROM months WHERE m < 12 " + ") " + "SELECT months.m AS m, "
				+ "       COALESCE(SUM(CAST(i.total_amount AS DECIMAL(12,2))),0) AS total_sales " + "FROM months "
				+ "LEFT JOIN invoices i " + "  ON MONTH(STR_TO_DATE(TRIM(i.in_date), '%Y-%m-%d')) = months.m "
				+ " AND YEAR(STR_TO_DATE(TRIM(i.in_date), '%Y-%m-%d')) = ? " + "GROUP BY months.m "
				+ "ORDER BY months.m";

		XYChart.Series<String, Number> series = new XYChart.Series<>();
		series.setName("Sales " + year);

		try (Connection c = connectDB(); PreparedStatement ps = c.prepareStatement(sql)) {

			ps.setInt(1, year);

			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					int month = rs.getInt("m");
					double total = rs.getDouble("total_sales");
					series.getData().add(new XYChart.Data<>(monthName(month), total));
				}
			}

			salesLineChart.getData().add(series);
			series.getNode().setStyle("-fx-stroke: #1f4fd8; " + "-fx-stroke-width: 3px;");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void loadCategoryDistribution() {
		System.out.println("categoryPieChart = " + categoryPieChart);
		if (categoryPieChart == null)
			return;

		categoryPieChart.getData().clear();

		String sql = "SELECT c.cate_name AS category_name, COUNT(*) AS cnt " + "FROM category c "
				+ "JOIN product p ON p.category_id = c.category_id " + "GROUP BY c.category_id, c.cate_name "
				+ "ORDER BY cnt DESC";

		try (Connection c = connectDB();
				PreparedStatement ps = c.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			ObservableList<PieChart.Data> data = FXCollections.observableArrayList();
			int total = 0;

			while (rs.next()) {
				String name = rs.getString("category_name");
				int cnt = rs.getInt("cnt");
				total += cnt;
				data.add(new PieChart.Data(name, cnt));
			}

			if (total == 0)
				return;

			for (PieChart.Data d : data) {
				double percent = (d.getPieValue() * 100.0) / total;
				d.setName(d.getName() + " (" + String.format("%.0f", percent) + "%)");
			}

			categoryPieChart.setData(data);
			categoryPieChart.setStartAngle(90);
			categoryPieChart.setLegendVisible(true);
			categoryPieChart.setLabelsVisible(true);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void loadTotalRevenue() {

		String sql = "SELECT SUM(total_amount) FROM Invoices";

		try (Connection c = connectDB();
				PreparedStatement p = c.prepareStatement(sql);
				ResultSet r = p.executeQuery()) {

			if (r.next()) {
				double total = r.getDouble(1);
				totalRevenueLabel.setText("$" + total);
			}

		} catch (Exception e) {
			totalRevenueLabel.setText("0");
			e.printStackTrace();
		}
	}

	private void loadNewCustomers() {

		String sql = "SELECT COUNT(*) FROM Customer";

		try (Connection c = connectDB();
				PreparedStatement p = c.prepareStatement(sql);
				ResultSet r = p.executeQuery()) {

			if (r.next()) {
				newCustomersLabel.setText(r.getString(1));
			}

		} catch (Exception e) {
			newCustomersLabel.setText("0");
			e.printStackTrace();
		}
	}

	private void loadTopProduct() {

		String sql = "SELECT p.prod_name, COUNT(*) AS cnt " + "FROM pro_ord po "
				+ "JOIN Product p ON po.product_id = p.product_ID " + "GROUP BY p.prod_name " + "ORDER BY cnt DESC "
				+ "LIMIT 1";

		try (Connection c = connectDB();
				PreparedStatement p = c.prepareStatement(sql);
				ResultSet r = p.executeQuery()) {

			if (r.next()) {
				topProductLabel.setText(r.getString("prod_name"));
			}

		} catch (Exception e) {
			topProductLabel.setText("N/A");
			e.printStackTrace();
		}
	}
}