CREATE TABLE users (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

CREATE TABLE wallets (
    id INT PRIMARY KEY,
    user_id INT REFERENCES users(id),
    balance NUMERIC(19, 4) NOT NULL
);

INSERT INTO users (id, name) VALUES (1, 'Prajwal'), (2, 'Ravi');
INSERT INTO wallets (id, user_id, balance) VALUES (101, 1, 500.00);

SELECT u.name, w.balance
FROM users u
LEFT JOIN wallets w
ON u.id = w.user_id;