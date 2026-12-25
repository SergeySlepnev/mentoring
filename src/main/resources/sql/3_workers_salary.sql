/*
 Выведите имена сотрудников, чья зарплата выше, чем у их менеджеров.
 */

CREATE SCHEMA IF NOT EXISTS task_03;

SET SEARCH_PATH TO task_03;

CREATE TABLE IF NOT EXISTS SecondEmployee
(
    Id        INT,
    Name      VARCHAR(255),
    Salary    INT,
    ManagerId INT
);

TRUNCATE TABLE SecondEmployee;

INSERT INTO SecondEmployee (Id, Name, Salary, ManagerId)
VALUES ('1', 'Joe', '70000', '3');

INSERT INTO SecondEmployee (Id, Name, Salary, ManagerId)
VALUES ('2', 'Henry', '80000', '4');

INSERT INTO SecondEmployee (Id, Name, Salary, ManagerId)
VALUES ('3', 'Sam', '60000', NULL);

INSERT INTO SecondEmployee (Id, Name, Salary, ManagerId)
VALUES ('4', 'Max', '90000', NULL);

-- Решение

SELECT e.Name AS Employee
FROM SecondEmployee e
         JOIN SecondEmployee m ON e.ManagerId = m.Id
WHERE e.Salary > m.Salary;