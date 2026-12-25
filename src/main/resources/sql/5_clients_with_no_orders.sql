/**
  Найдите всех клиентов, которые не делали ни одного заказа.
 */

CREATE SCHEMA IF NOT EXISTS task_05;

SET SEARCH_PATH TO task_05;

CREATE TABLE IF NOT EXISTS Customers
(
    Id   INT,
    Name VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS Orders
(
    Id         INT,
    CustomerId INT
);

TRUNCATE TABLE Customers;

INSERT INTO Customers (Id, Name)
VALUES ('1', 'Joe');

INSERT INTO Customers (Id, Name)
VALUES ('2', 'Henry');

INSERT INTO Customers (Id, Name)
VALUES ('3', 'Sam');

INSERT INTO Customers (Id, Name)
VALUES ('4', 'Max');

TRUNCATE TABLE Orders;

INSERT INTO Orders (Id, CustomerId)
VALUES ('1', '3');

INSERT INTO Orders (Id, CustomerId)
VALUES ('2', '1');

-- Решение

SELECT c.Name AS Customers
FROM Customers c
         LEFT JOIN Orders o ON c.Id = o.CustomerId
WHERE o.Id IS NULL;