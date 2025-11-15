CREATE TABLE expenses (
    id INT PRIMARY KEY AUTO_INCREMENT,
    amount DOUBLE NOT NULL,
    category VARCHAR(50),
    date DATE,
    note VARCHAR(255)
);
