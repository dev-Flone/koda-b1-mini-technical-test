-- Question 5 - Database

-- 1
CREATE TABLE customers(
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

INSERT INTO customers(name)
    VALUES
        ('Ana'),
        ('Budi'),
        ('Citra'),
        ('Dimas'),
        ('Eka'),
        ('Fajar');

-- 2
CREATE TABLE products(
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    category VARCHAR(100) NOT NULL,
    price BIGINT NOT NULL CHECK(price >= 0)
);

INSERT INTO products(name, category, price)
    VALUES
        ('Keyboard', 'Accesories', 300000),
        ('Mouse', 'Accesories', 150000),
        ('Headset', 'Accesories', 450000),
        ('Monitor', 'Electronics', 1500000),
        ('Webcame', 'Electronics', 500000),
        ('Laptop', 'Electronics', 7000000),
        ('USB Cable', 'Accesories', 50000)

-- 3
CREATE TABLE orders(
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    customer_id BIGINT NOT NULL REFERENCES customers(id),
    status VARCHAR(20) NOT NULL CHECK (status IN ('COMPLETED', 'CANCELLED', 'PENDING'))
)

INSERT INTO orders(customer_id, status)
    VALUES 
        (1, 'COMPLETED'),
        (1, 'COMPLETED'),
        (2, 'COMPLETED'),
        (3, 'CANCELLED'),
        (4, 'COMPLETED'),
        (5, 'PENDING'),
        (6, 'COMPLETED');

-- 4
CREATE TABLE order_items(
    order_id BIGINT REFERENCES orders(id),
    product_id BIGINT REFERENCES products(id),
    quantity INT NOT NULL CHECK (quantity > 0),
    unit_price BIGINT NOT NULL CHECK (unit_price >= 0),

    PRIMARY KEY(order_id, product_id)
);

INSERT INTO order_items(order_id, product_id, quantity, unit_price)
    VALUES
        (5, 1, 1, 300000),
        (5, 2, 2, 150000),
        (6, 4, 1, 1500000),
        (7, 3, 2, 450000),
        (7, 5, 1, 500000),
        (8, 4, 2, 1500000),
        (9, 2, 2, 150000),
        (10, 6, 1, 7000000),
        (11, 7, 2, 50000);

SELECT * FROM customers;
SELECT * FROM orders;
SELECT * FROM order_items;
SELECT * FROM products;

-- Question 6
SELECT o.id as order_id, name as customer_name, SUM(quantity * unit_price) as total_amount
FROM orders o
JOIN customers c on c.id = o.customer_id
JOIN order_items oi ON o.id = oi.order_id
WHERE o.status = 'COMPLETED'
GROUP BY o.id, c.name
ORDER BY order_id

-- Question 7
SELECT o.customer_id, c.name as customer_name, SUM(quantity * unit_price) as total_spending
FROM orders o 
JOIN order_items oi on oi.order_id = o.id
JOIN customers c ON o.customer_id = c.id
WHERE o.status = 'COMPLETED'
GROUP BY o.customer_id, c.name
HAVING SUM(quantity * unit_price) >= 1000000
ORDER BY total_spending DESC, o.customer_id ASC

-- Question 8
SELECT p.id as product_id, p.name as product_name, price
FROM products p
WHERE price > (
    SELECT AVG(price)
    FROM products
)
ORDER BY price DESC;

-- Question 9
SELECT c.id, c.name
FROM customers c
WHERE NOT EXISTS(
    SELECT
    FROM orders o
    WHERE c.id = o.customer_id AND status = 'COMPLETED'
)
ORDER BY c.id ASC;


-- SURRENDER

-- Question 10
WITH best_selling_products AS(
    SELECT p.id AS product_id, p.category, p.name as product_name, SUM(oi.quantity) as total_sold
    FROM products p
    JOIN order_items oi ON p.id = oi.product_id
    JOIN orders o ON oi.order_id = o.id
    WHERE o.status = 'COMPLETED'
    GROUP BY p.id, p.category, p.name
),
ranked_products AS(
    SELECT product_id, category, product_name, total_sold,
    RANK() OVER (
        PARTITION BY category
        ORDER BY total_sold DESC
        ) as sales_rank
    FROM best_selling_products

)
SELECT category, product_name, total_sold
FROM ranked_products
WHERE sales_rank = 1
ORDER BY category ASC, product_id ASC;







