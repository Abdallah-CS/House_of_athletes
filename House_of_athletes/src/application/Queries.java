package application;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Queries {

    private static final String db_user = "root";
    private static final String db_pass = "12345";
    private static final String host = "127.0.0.1";
    private static final String port = "3306";
    private static final String db_name = "house_of_athletes";

    private Connection getConnection() throws SQLException, ClassNotFoundException {
        String url = "jdbc:mysql://" + host + ":" + port + "/" + db_name
                + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(url, db_user, db_pass);
    }

    public static class QueryResult {
        public final List<String> columns;
        public final List<List<Object>> rows;

        public QueryResult(List<String> columns, List<List<Object>> rows) {
            this.columns = columns;
            this.rows = rows;
        }
    }

    private QueryResult runSelect(String sql, Object... params) throws Exception {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            for (int i = 0; i < params.length; i++) {
                ps.setObject(i + 1, params[i]);
            }

            try (ResultSet rs = ps.executeQuery()) {
                ResultSetMetaData md = rs.getMetaData();
                int n = md.getColumnCount();

                List<String> cols = new ArrayList<>();
                for (int i = 1; i <= n; i++) cols.add(md.getColumnLabel(i));

                List<List<Object>> rows = new ArrayList<>();
                while (rs.next()) {
                    List<Object> row = new ArrayList<>();
                    for (int i = 1; i <= n; i++) row.add(rs.getObject(i));
                    rows.add(row);
                }
                return new QueryResult(cols, rows);
            }
        }
    }

    // q1
    public QueryResult customerLifetimeValue() throws Exception {
        String sql = """
            select c.customer_id, c.name as customer_name,
                   count(o.order_id) as orders_count,
                   coalesce(sum(o.total_price),0) as total_spent,
                   max(o.order_date) as last_order_date
            from customer c
            left join orders o on o.customer_id = c.customer_id
            group by c.customer_id, c.name
            order by total_spent desc
        """;
        return runSelect(sql);
    }

    // q2
    public QueryResult totalValueEachProduct() throws Exception {
        return runSelect("""
            select product_id, prod_name, price, quantity,
                   price * quantity as total_value
            from product
            order by total_value desc
        """);
    }

    // q3
    public QueryResult employeeWhoSoldOrder(int orderId) throws Exception {
        return runSelect("""
            select e.employee_id, e.name, e.position
            from employee e
            join orders o on o.employee_id = e.employee_id
            where o.order_id = ?
        """, orderId);
    }

    // q4
    public QueryResult productsLessThanTen() throws Exception {
        return runSelect("""
            select product_id, prod_name, quantity
            from product
            where quantity < 10
            order by quantity asc
        """);
    }

    // q5
    public QueryResult productsByCategory(int categoryId) throws Exception {
        return runSelect("""
            select product_id, prod_name, price, quantity
            from product
            where category_id = ?
        """, categoryId);
    }

    // q6
    public QueryResult productsWithDiscount() throws Exception {
        return runSelect("""
            select p.product_id, p.prod_name, p.price,
                   d.discoutn_id, d.dis_type, d.dis_value
            from product p
            join discount d on d.product_id = p.product_id
        """);
    }

    // q7
    public QueryResult bestSellingProducts() throws Exception {
        return runSelect("""
            select p.product_id, p.prod_name, count(*) as times_sold
            from pro_ord po
            join product p on p.product_id = po.product_id
            group by p.product_id, p.prod_name
            order by times_sold desc
        """);
    }

    // q8
    public QueryResult highestStockProduct() throws Exception {
        return runSelect("""
            select product_id, prod_name, quantity
            from product
            order by quantity desc
            limit 1
        """);
    }

    // q9
    public QueryResult averagePrice() throws Exception {
        return runSelect("select avg(price) as avg_price from product");
    }

    // q10
    public QueryResult productPricesPerSupplierFromPurchases() throws Exception {
        return runSelect("""
            select s.supplier_id, s.name as supplier_name,
                   p.product_id, p.prod_name, p.price, pu.quantity
            from purchases pu
            join supplier s on s.supplier_id = pu.supplier_id
            join product p on p.product_id = pu.product_id
        """);
    }

    // q11
    public QueryResult returnedProductsWithReason() throws Exception {
        return runSelect("""
            select r.return_id, r.reason,
                   p.product_id, p.prod_name
            from return_in r
            join ret_prod rp on rp.return_id = r.return_id
            join product p on p.product_id = rp.product_id
        """);
    }

    // q12
    public QueryResult topTenSellingItems() throws Exception {
        return runSelect("""
            select p.product_id, p.prod_name, count(*) as times_sold
            from pro_ord po
            join product p on p.product_id = po.product_id
            group by p.product_id, p.prod_name
            order by times_sold desc
            limit 10
        """);
    }

    // q13
    public QueryResult lastTenOrders() throws Exception {
        return runSelect("""
            select order_id, customer_id, employee_id, total_price, order_date
            from orders
            order by order_date desc
            limit 10
        """);
    }

    // q14
    public QueryResult productsNeverSold() throws Exception {
        return runSelect("""
            select p.product_id, p.prod_name
            from product p
            left join pro_ord po on po.product_id = p.product_id
            where po.product_id is null
        """);
    }

    // q15
    public QueryResult invoicesWithDates() throws Exception {
        return runSelect("""
            select invoices_id, order_id, in_date, total_amount
            from invoices
            order by in_date desc
        """);
    }

    // q16
    public QueryResult productsByBrand(String brand) throws Exception {
        return runSelect("""
            select product_id, prod_name, price, quantity
            from product
            where prod_name like concat('%', ?, '%')
        """, brand);
    }

    // q17
    public QueryResult topThreeCustomersByOrders() throws Exception {
        return runSelect("""
            select c.customer_id, c.name, count(o.order_id) as orders_count
            from customer c
            join orders o on o.customer_id = c.customer_id
            group by c.customer_id, c.name
            order by orders_count desc
            limit 3
        """);
    }

    // q18
    public QueryResult productsNoDiscount() throws Exception {
        return runSelect("""
            select p.product_id, p.prod_name, p.price
            from product p
            left join discount d on d.product_id = p.product_id
            where d.product_id is null
        """);
    }

    // q19
    public QueryResult employeeAbsentDays(int month, int year) throws Exception {
        return runSelect("""
            select e.employee_id, e.name,
                   (30 - count(o.order_id)) as absent_days
            from employee e
            left join orders o
                on o.employee_id = e.employee_id
               and month(o.order_date) = ?
               and year(o.order_date) = ?
            group by e.employee_id, e.name
        """, month, year);
    }

    // q20
    public QueryResult employeesWorkedLastMonth(int month, int year) throws Exception {
        return runSelect("""
            select distinct e.employee_id, e.name, e.position
            from employee e
            join orders o on o.employee_id = e.employee_id
            where month(o.order_date) = ?
              and year(o.order_date) = ?
        """, month, year);
    }

    // q21
    public QueryResult mostExpensivePerCategory() throws Exception {
        return runSelect("""
            select c.category_id, c.cate_name,
                   p.product_id, p.prod_name, p.price
            from category c
            join product p on p.category_id = c.category_id
            where p.price = (
                select max(p2.price)
                from product p2
                where p2.category_id = c.category_id
            )
        """);
    }

    // q22
    public QueryResult cheapestPerCategory() throws Exception {
        return runSelect("""
            select c.category_id, c.cate_name,
                   p.product_id, p.prod_name, p.price
            from category c
            join product p on p.category_id = c.category_id
            where p.price = (
                select min(p2.price)
                from product p2
                where p2.category_id = c.category_id
            )
        """);
    }

    // q23
    public QueryResult totalSalesByMonthYear(int month, int year) throws Exception {
        return runSelect("""
            select ? as month, ? as year,
                   coalesce(sum(cast(total_amount as decimal(12,2))),0) as total_sales
            from invoices
            where month(in_date) = ?
              and year(in_date) = ?
        """, month, year, month, year);
    }

    // q24
    public QueryResult ordersCountByYear(int year) throws Exception {
        return runSelect("""
            select ? as year, count(*) as orders_count
            from orders
            where year(order_date) = ?
        """, year, year);
    }

    // q25
    public QueryResult ordersPerMonthInYear(int year) throws Exception {
        return runSelect("""
            select month(order_date) as month,
                   count(*) as orders_count
            from orders
            where year(order_date) = ?
            group by month
            order by month
        """, year);
    }

    // q26
    public QueryResult ordersByPaymentValue(double minAmount) throws Exception {
        return runSelect("""
            select o.order_id, o.total_price, i.in_date
            from orders o
            join invoices i on i.order_id = o.order_id
            where cast(i.total_amount as decimal(12,2)) >= ?
        """, minAmount);
    }
}
