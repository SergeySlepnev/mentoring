/*
Напишите запрос, который возвращает вторую по величине зарплату (если такой нет — вернуть `null`):
 */

CREATE SCHEMA IF NOT EXISTS task_02;

SET SEARCH_PATH TO task_02;

CREATE TABLE IF NOT EXISTS Employee
(
    Id     INT,
    Salary INT
);

TRUNCATE TABLE Employee;

INSERT INTO Employee (Id, Salary)
VALUES ('1', '100');

INSERT INTO Employee (Id, Salary)
VALUES ('2', '200');

INSERT INTO Employee (Id, Salary)
VALUES ('3', '300');

-- Решение

SELECT MAX(Salary) AS SecondHighestSalary
FROM Employee
WHERE Salary < (SELECT MAX(Salary) FROM Employee);