CREATE TABLE orders (
    order_id VARCHAR(50) PRIMARY KEY,
    side CHAR(1) NOT NULL,          -- 1=Buy, 2=Sell
    quantity INT NOT NULL,
    symbol VARCHAR(20) NOT NULL,
    price DOUBLE NOT NULL,
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE executions (
    exec_id VARCHAR(50) PRIMARY KEY,
    order_id VARCHAR(50),
    traded_qty INT,
    trade_price DOUBLE,
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (order_id) REFERENCES orders(order_id)
);
