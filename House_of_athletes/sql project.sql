CREATE DATABASE House_of_athletes;
USE House_of_athletes;

CREATE TABLE Customer (
    customer_ID INT PRIMARY KEY NOT NULL,
    address VARCHAR(32),
    name VARCHAR(32),
    phone INT,
    email VARCHAR(32)
);

ALTER TABLE Customer MODIFY phone VARCHAR(30);
ALTER TABLE Customer MODIFY customer_ID INT NOT NULL AUTO_INCREMENT;

INSERT INTO Customer (address, name, phone, email) VALUES
('Ramallah','Ahmad','0590000000','ahmad@example.com'),
('Nablus','Lina','0591111111','lina@example.com'),
('Hebron','Omar','0592222222','omar@example.com'),
('Jenin','Sara','0593333333','sara@example.com'),
('Bethlehem','Nour','0594444444','nour@example.com');

CREATE TABLE Supplier (
    Supplier_ID INT PRIMARY KEY NOT NULL,
    name VARCHAR(32),
    phone INT,
    address VARCHAR(32)
);

ALTER TABLE Supplier MODIFY phone VARCHAR(20);
ALTER TABLE Supplier MODIFY Supplier_ID INT NOT NULL AUTO_INCREMENT;

INSERT INTO Supplier (name, phone, address) VALUES
('ABC Supplies','123456789','Main Street'),
('FitGear','555111222','Industrial Zone'),
('ProSports','555333444','City Center');

CREATE TABLE category (
    category_id INT PRIMARY KEY NOT NULL,
    cate_name VARCHAR(32),
    cate_description VARCHAR(32)
);

ALTER TABLE category MODIFY category_id INT NOT NULL AUTO_INCREMENT;

INSERT INTO category (cate_name, cate_description) VALUES
('Electronics','Devices'),
('Shoes','Sport Shoes'),
('Apparel','Clothes');
INSERT INTO category (cate_name)
VALUES ('Accessories');

CREATE TABLE Employee(
    Employee_ID INT PRIMARY KEY NOT NULL,
    Salary INT,
    Name VARCHAR(32),
    Position VARCHAR(32)
);

ALTER TABLE Employee MODIFY Employee_ID INT NOT NULL AUTO_INCREMENT;
ALTER TABLE Employee MODIFY Salary VARCHAR(20);

INSERT INTO Employee (Salary, Name, Position) VALUES
('3500','Ali','Manager'),
('2800','Mona','Sales'),
('3000','Kareem','Sales');

CREATE TABLE Product (
    product_ID INT PRIMARY KEY NOT NULL,
    price INT,
    category_id INT,
    prod_name VARCHAR(32),
    quantity INT,
    FOREIGN KEY (category_id) REFERENCES category(category_id)
);

ALTER TABLE Product MODIFY product_ID INT NOT NULL AUTO_INCREMENT;

INSERT INTO Product (price, category_id, prod_name, quantity) VALUES
(500,1,'Smartphone',15),
(120,2,'Nike React',8),
(95,2,'Adidas Run',25),
(60,3,'Training Tee',5),
(220,1,'Smart Watch',12),
(35,3,'Sports Cap',40);

INSERT INTO product (prod_name, price, quantity, category_id)
VALUES ('Sport Cap', 25, 40,
       (SELECT category_id FROM category WHERE cate_name = 'Accessories'));

CREATE TABLE Warehouse(
    warehouse_id INT PRIMARY KEY NOT NULL AUTO_INCREMENT,
    war_name VARCHAR(32),
    location VARCHAR(32)
);

INSERT INTO Warehouse (war_name, location) VALUES
('Main Storage','Amman'),
('Branch Store','Ramallah');

CREATE TABLE stock (
    warehouse_id INT NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL DEFAULT 0,
    last_update DATETIME DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    PRIMARY KEY (warehouse_id, product_id),

    FOREIGN KEY (product_id) REFERENCES Product(product_ID),
    FOREIGN KEY (warehouse_id) REFERENCES Warehouse(warehouse_id)
);

INSERT INTO stock (warehouse_id, product_id, quantity, last_update) VALUES
(1,1,40,'2026-01-10'),
(1,2,20,'2026-01-10'),
(1,3,35,'2026-01-10'),
(2,4,15,'2026-01-10'),
(2,6,60,'2026-01-10');

CREATE TABLE orders (
    order_id INT PRIMARY KEY NOT NULL,
    customer_Id INT NOT NULL,
    employee_id INT NOT NULL,
    total_price INT,
    order_date VARCHAR(32),
    FOREIGN KEY (customer_Id) REFERENCES Customer(customer_ID),
    FOREIGN KEY (employee_id) REFERENCES Employee(Employee_ID)
);

ALTER TABLE orders MODIFY order_id INT NOT NULL AUTO_INCREMENT;

INSERT INTO orders (customer_Id, employee_id, total_price, order_date) VALUES
(1,2,250,'2024-02-12'),
(2,2,120,'2024-12-01'),
(3,3,560,'2025-01-10'),
(1,3,60,'2025-07-21'),
(4,2,720,'2025-11-05'),
(5,1,250,'2026-01-10'),
(2,1,500,'2026-02-14'),
(3,2,95,'2026-03-03');

CREATE TABLE pro_ord (
    product_id INT,
    order_id INT,
    PRIMARY KEY (product_id, order_id),
    FOREIGN KEY (product_id) REFERENCES Product(product_ID),
    FOREIGN KEY (order_id) REFERENCES orders(order_id)
);

INSERT INTO pro_ord VALUES (2,1),(6,1), (3,2), (1,3),(5,3), (4,4), (1,5),(2,5), (2,6),(6,6), (1,7), (3,8);

CREATE TABLE Invoices(
    Invoices_ID INT PRIMARY KEY NOT NULL,
    in_date VARCHAR(32),
    total_amount VARCHAR(32),
    order_id INT NOT NULL,
    FOREIGN KEY (order_id) REFERENCES orders(order_id)
);

ALTER TABLE Invoices MODIFY Invoices_ID INT NOT NULL AUTO_INCREMENT;

INSERT INTO Invoices (in_date, total_amount, order_id) VALUES
('2024-02-13','250',1),
('2024-12-02','120',2),
('2025-01-11','560',3),
('2025-07-22','60',4),
('2025-11-06','720',5),
('2026-01-11','250',6),
('2026-02-15','500',7),
('2026-03-04','95',8);

CREATE TABLE Return_in(
    Return_ID INT PRIMARY KEY NOT NULL,
    order_id INT,
    reason VARCHAR(32),
    FOREIGN KEY (order_id) REFERENCES orders(order_id)
);

ALTER TABLE Return_in MODIFY Return_ID INT NOT NULL AUTO_INCREMENT;

INSERT INTO Return_in (order_id, reason) VALUES (6,'Damaged item'), (3,'Wrong size');

CREATE TABLE ret_prod(
    return_id INT,
    product_id INT,
    PRIMARY KEY (return_id, product_id),
    FOREIGN KEY (product_id) REFERENCES Product(product_ID),
    FOREIGN KEY (return_id) REFERENCES Return_in(Return_ID)
);

INSERT INTO ret_prod VALUES (1,2), (2,5);

CREATE TABLE discount(
    Discoutn_ID INT PRIMARY KEY NOT NULL,
    dis_type VARCHAR(32),
    dis_value INT,
    product_id INT,
    FOREIGN KEY (product_id) REFERENCES Product(product_ID)
);

ALTER TABLE discount MODIFY Discoutn_ID INT NOT NULL AUTO_INCREMENT;

INSERT INTO discount (dis_type, dis_value, product_id) VALUES ('Percent',20,2), ('Value',15,4);

CREATE TABLE shop (
    shop_id INT PRIMARY KEY NOT NULL,
    shop_name VARCHAR(32),
    shop_address VARCHAR(32),
    employee_id INT,
    supplier_id INT,
    FOREIGN KEY (employee_id) REFERENCES Employee(Employee_ID),
    FOREIGN KEY (supplier_id) REFERENCES Supplier(Supplier_ID)
);

ALTER TABLE shop MODIFY shop_id INT NOT NULL AUTO_INCREMENT;

INSERT INTO shop (shop_name, shop_address, employee_id, supplier_id) VALUES ('City Sports Center','Baghdad Street',1,1), ('Runner Corner','Ramallah Downtown',2,2);


CREATE TABLE Purchases (
    purchases_ID INT PRIMARY KEY NOT NULL AUTO_INCREMENT,
    supplier_id INT NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    p_date VARCHAR(32),

    FOREIGN KEY (supplier_id) REFERENCES Supplier(Supplier_ID),
    FOREIGN KEY (product_id) REFERENCES Product(product_ID)
);

INSERT INTO Purchases (supplier_id, product_id, quantity, p_date) VALUES (1,1,5,'2026-01-09'), (2,2,10,'2026-01-10'), (3,4,7,'2026-01-12');

SELECT * FROM Customer;
SELECT * FROM Supplier;
SELECT * FROM category;
SELECT * FROM Employee;
SELECT * FROM Product;
SELECT * FROM Warehouse;
SELECT * FROM stock;
SELECT * FROM orders;
SELECT * FROM pro_ord;
SELECT * FROM Invoices;
SELECT * FROM Return_in;
SELECT * FROM ret_prod;
SELECT * FROM discount;
SELECT * FROM shop;
SELECT * FROM Purchases;