CREATE TABLE product (
    id    INT PRIMARY KEY,
    name  VARCHAR(40) NOT NULL,
    price INT NOT NULL,
    stock INT NOT NULL
);
CREATE TABLE payment (
    id         INT AUTO_INCREMENT PRIMARY KEY,
    product_id INT NOT NULL,
    amount     INT NOT NULL
);
CREATE TABLE journal (
    id   INT AUTO_INCREMENT PRIMARY KEY,
    text VARCHAR(80) NOT NULL
);
