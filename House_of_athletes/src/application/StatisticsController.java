package application;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class StatisticsController {

	@FXML
	private ComboBox<String> statsCombo;
	@FXML
	private TextField paramField;
	@FXML
	private TextField monthField;
	@FXML
	private TextField yearField;
	@FXML
	private Label hintLabel;
	@FXML
	private Label resultLabel;
	@FXML
	private TableView<ObservableList<Object>> statsTable;

	private Queries dao = new Queries();

	@FXML
	public void initialize() {
		statsCombo.setItems(FXCollections.observableArrayList(" Customer lifetime value",
				" Total value of each product", " Employee who sold order", " Products < 10", " Products by category",
				" Products with discount", " Best selling products", " Highest stock product", " Average product price",
				" Product prices per supplier", " Returned products", " Top 10 selling items", " Last 10 orders",
				" Products never sold", " Invoices with dates", " Products by brand", " Top 3 customers",
				" Products no discount", " Employee absent days", " Employees worked last month",
				" Most expensive per category", " Cheapest per category", " Total sales by month and year",
				" Orders count by year", " Orders per month in year", " Orders by payment value"));
	}

	@FXML
	public void runQuery() {
		hintLabel.setText("");
		resultLabel.setText("");

		String s = statsCombo.getValue();
		if (s == null) {
			hintLabel.setText("Choose a query first.");
			return;
		}

		String param = paramField.getText() == null ? "" : paramField.getText().trim();
		String month = monthField.getText() == null ? "" : monthField.getText().trim();
		String year = yearField.getText() == null ? "" : yearField.getText().trim();

		int qNum = statsCombo.getSelectionModel().getSelectedIndex() + 1;

		try {
			Queries.QueryResult qr;

			switch (qNum) {
			case 1 -> qr = dao.customerLifetimeValue();
			case 2 -> qr = dao.totalValueEachProduct();
			case 3 -> {
				if (param.isEmpty()) {
					hintLabel.setText("Enter orderId.");
					return;
				}
				qr = dao.employeeWhoSoldOrder(Integer.parseInt(param));
			}
			case 4 -> qr = dao.productsLessThanTen();
			case 5 -> {
				if (param.isEmpty()) {
					hintLabel.setText("Enter categoryId.");
					return;
				}
				qr = dao.productsByCategory(Integer.parseInt(param));
			}
			case 6 -> qr = dao.productsWithDiscount();
			case 7 -> qr = dao.bestSellingProducts();
			case 8 -> qr = dao.highestStockProduct();
			case 9 -> qr = dao.averagePrice();
			case 10 -> qr = dao.productPricesPerSupplierFromPurchases();
			case 11 -> qr = dao.returnedProductsWithReason();
			case 12 -> qr = dao.topTenSellingItems();
			case 13 -> qr = dao.lastTenOrders();
			case 14 -> qr = dao.productsNeverSold();
			case 15 -> qr = dao.invoicesWithDates();
			case 16 -> {
				if (param.isEmpty()) {
					hintLabel.setText("Enter brand name.");
					return;
				}
				qr = dao.productsByBrand(param);
			}
			case 17 -> qr = dao.topThreeCustomersByOrders();
			case 18 -> qr = dao.productsNoDiscount();
			case 19 -> {
				if (month.isEmpty() || year.isEmpty()) {
					hintLabel.setText("Enter month and year.");
					return;
				}
				qr = dao.employeeAbsentDays(Integer.parseInt(month), Integer.parseInt(year));
			}
			case 20 -> {
				if (month.isEmpty() || year.isEmpty()) {
					hintLabel.setText("Enter month and year.");
					return;
				}
				qr = dao.employeesWorkedLastMonth(Integer.parseInt(month), Integer.parseInt(year));
			}
			case 21 -> qr = dao.mostExpensivePerCategory();
			case 22 -> qr = dao.cheapestPerCategory();
			case 23 -> {
				if (month.isEmpty() || year.isEmpty()) {
					hintLabel.setText("Enter month and year.");
					return;
				}
				qr = dao.totalSalesByMonthYear(Integer.parseInt(month), Integer.parseInt(year));
			}
			case 24 -> {
				if (year.isEmpty()) {
					hintLabel.setText("Enter year.");
					return;
				}
				qr = dao.ordersCountByYear(Integer.parseInt(year));
			}
			case 25 -> {
				if (year.isEmpty()) {
					hintLabel.setText("Enter year.");
					return;
				}
				qr = dao.ordersPerMonthInYear(Integer.parseInt(year));
			}
			case 26 -> {
				if (param.isEmpty()) {
					hintLabel.setText("Enter minimum payment.");
					return;
				}
				qr = dao.ordersByPaymentValue(Double.parseDouble(param));
			}
			default -> {
				hintLabel.setText("Query not implemented.");
				return;
			}
			}

			fillTable(qr);
			resultLabel.setText("rows: " + qr.rows.size());

		} catch (Exception e) {
			hintLabel.setText("Error: " + e.getMessage());
		}
	}

	private void fillTable(Queries.QueryResult qr) {
		statsTable.getColumns().clear();
		statsTable.getItems().clear();

		for (int i = 0; i < qr.columns.size(); i++) {
			final int idx = i;
			TableColumn<ObservableList<Object>, Object> col = new TableColumn<>(qr.columns.get(i));
			col.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().get(idx)));
			statsTable.getColumns().add(col);
		}

		ObservableList<ObservableList<Object>> data = FXCollections.observableArrayList();
		for (var r : qr.rows) {
			data.add(FXCollections.observableArrayList(r));
		}
		statsTable.setItems(data);
	}
}