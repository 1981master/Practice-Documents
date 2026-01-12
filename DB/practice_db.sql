-- ==========================================
-- DATABASE: PRACTICE_DB
-- ==========================================
DROP DATABASE IF EXISTS practice_db;
CREATE DATABASE practice_db;
USE practice_db;

-- ==========================================
-- TABLE 1: CUSTOMER
-- ==========================================
CREATE TABLE customer (
    customer_id INT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(50),
    last_name VARCHAR(50),
    email VARCHAR(100) UNIQUE,
    phone VARCHAR(20),
    address VARCHAR(255),
    city VARCHAR(50),
    state VARCHAR(50),
    country VARCHAR(50),
    created_at DATETIME DEFAULT NOW()
);

INSERT INTO customer (first_name, last_name, email, phone, address, city, state, country)
VALUES
('Alice', 'Johnson', 'alice@mail.com', '111-222', '123 Main St', 'Austin', 'TX', 'USA'),
('Bob', 'Smith', 'bob@mail.com', '222-333', '45 North St', 'Dallas', 'TX', 'USA'),
('Charlie', 'Lee', 'charlie@mail.com', '333-444', '67 West St', 'Houston', 'TX', 'USA');


-- ==========================================
-- TABLE 2: STORE
-- ==========================================
CREATE TABLE store (
    store_id INT PRIMARY KEY AUTO_INCREMENT,
    store_name VARCHAR(100),
    location VARCHAR(100),
    manager_name VARCHAR(100),
    opened_date DATE,
    status VARCHAR(20)
);

INSERT INTO store (store_name, location, manager_name, opened_date, status)
VALUES
('Walmart North', 'Austin', 'Karen Miles', '2019-07-10', 'OPEN'),
('Target Central', 'Dallas', 'Sam Wilson', '2020-02-18', 'OPEN'),
('BestBuy South', 'Houston', 'Liam Carter', '2018-11-05', 'CLOSED');


-- ==========================================
-- TABLE 3: ITEM
-- ==========================================
CREATE TABLE item (
    item_id INT PRIMARY KEY AUTO_INCREMENT,
    item_name VARCHAR(100),
    category VARCHAR(50),
    brand VARCHAR(50),
    barcode VARCHAR(30),
    cost_price DECIMAL(10,2),
    sale_price DECIMAL(10,2),
    store_id INT,
    created_at DATETIME DEFAULT NOW(),
    FOREIGN KEY (store_id) REFERENCES store(store_id)
);

INSERT INTO item (item_name, category, brand, barcode, cost_price, sale_price, store_id)
VALUES
('iPhone 14', 'Electronics', 'Apple', 'IP14-ABC', 699, 999, 1),
('Samsung TV 55"', 'Electronics', 'Samsung', 'TV55-XYZ', 400, 650, 2),
('Nike Shoes', 'Fashion', 'Nike', 'NK-SHOE', 60, 120, 1);


-- ==========================================
-- TABLE 4: SALE
-- ==========================================
CREATE TABLE sale (
    sale_id INT PRIMARY KEY AUTO_INCREMENT,
    customer_id INT,
    store_id INT,
    sale_date DATETIME DEFAULT NOW(),
    total_amount DECIMAL(10,2),
    payment_method VARCHAR(30),
    FOREIGN KEY (customer_id) REFERENCES customer(customer_id),
    FOREIGN KEY (store_id) REFERENCES store(store_id)
);

INSERT INTO sale (customer_id, store_id, total_amount, payment_method)
VALUES
(1, 1, 999, 'Card'),
(2, 2, 650, 'Cash'),
(3, 1, 120, 'Card');


-- ==========================================
-- TABLE 5: SALE_ITEM
-- ==========================================
CREATE TABLE sale_item (
    sale_item_id INT PRIMARY KEY AUTO_INCREMENT,
    sale_id INT,
    item_id INT,
    quantity INT,
    unit_price DECIMAL(10,2),
    total_price DECIMAL(10,2),
    FOREIGN KEY (sale_id) REFERENCES sale(sale_id),
    FOREIGN KEY (item_id) REFERENCES item(item_id)
);

INSERT INTO sale_item (sale_id, item_id, quantity, unit_price, total_price)
VALUES
(1, 1, 1, 999, 999),
(2, 2, 1, 650, 650),
(3, 3, 1, 120, 120);


-- ==========================================
-- TABLE 6: EMPLOYEE
-- ==========================================
CREATE TABLE employee (
    employee_id INT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(50),
    last_name VARCHAR(50),
    position VARCHAR(50),
    salary DECIMAL(10,2),
    hire_date DATE,
    store_id INT,
    manager_id INT NULL,
    FOREIGN KEY (store_id) REFERENCES store(store_id),
    FOREIGN KEY (manager_id) REFERENCES employee(employee_id)
);

INSERT INTO employee (first_name, last_name, position, salary, hire_date, store_id, manager_id)
VALUES
('Sam', 'White', 'Manager', 80000, '2020-01-01', 1, NULL),
('John', 'Davis', 'Cashier', 35000, '2021-03-15', 1, 1),
('Lara', 'Scott', 'Sales Associate', 30000, '2022-08-20', 2, NULL);

-- ==========================================
-- DONE
-- ==========================================


