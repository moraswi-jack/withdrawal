-- Insert sample investors
INSERT INTO investors (id, name, email, age, account_type) VALUES (1, 'John Doe', 'john.doe@example.com', 70, 'RETIREMENT');
INSERT INTO investors (id, name, email, age, account_type) VALUES (2, 'Jane Smith', 'jane.smith@example.com', 45, 'REGULAR');
INSERT INTO investors (id, name, email, age, account_type) VALUES (3, 'Bob Johnson', 'bob.johnson@example.com', 68, 'RETIREMENT');
INSERT INTO investors (id, name, email, age, account_type) VALUES (4, 'Alice Brown', 'alice.brown@example.com', 35, 'REGULAR');

-- Insert sample products
INSERT INTO products (id, name, type, balance, investor_id) VALUES (101, 'Retirement Fund 2025', 'RETIREMENT', 150000.00, 1);
INSERT INTO products (id, name, type, balance, investor_id) VALUES (102, 'Growth Stock Portfolio', 'REGULAR', 75000.00, 1);
INSERT INTO products (id, name, type, balance, investor_id) VALUES (103, 'Balanced Fund', 'REGULAR', 50000.00, 2);
INSERT INTO products (id, name, type, balance, investor_id) VALUES (104, 'Retirement Annuity', 'RETIREMENT', 200000.00, 3);
INSERT INTO products (id, name, type, balance, investor_id) VALUES (105, 'Money Market', 'REGULAR', 30000.00, 3);
INSERT INTO products (id, name, type, balance, investor_id) VALUES (106, 'Index Fund', 'REGULAR', 45000.00, 4);

-- Insert sample withdrawal history
INSERT INTO withdrawal_requests (id, investor_id, product_id, product_name, amount, status, notes, timestamp) VALUES (1001, 1, 101, 'Retirement Fund 2025', 10000.00, 'APPROVED', 'Monthly withdrawal', '2026-05-01 10:30:00');
INSERT INTO withdrawal_requests (id, investor_id, product_id, product_name, amount, status, notes, timestamp) VALUES (1002, 1, 101, 'Retirement Fund 2025', 5000.00, 'APPROVED', 'Emergency funds', '2026-05-15 14:20:00');
INSERT INTO withdrawal_requests (id, investor_id, product_id, product_name, amount, status, notes, timestamp) VALUES (1003, 3, 104, 'Retirement Annuity', 15000.00, 'APPROVED', 'Retirement payout', '2026-05-10 09:15:00');
