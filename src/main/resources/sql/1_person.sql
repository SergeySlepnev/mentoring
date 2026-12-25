/**
Сформируйте отчёт, который выведет для каждой персоны (Person) её имя,
фамилию, город и штат. Если адреса нет, поля City и State должны быть пустыми.
Ожидаемый результат:
FirstName, LastName, City, State
 */

CREATE SCHEMA IF NOT EXISTS task_01;

SET SEARCH_PATH TO task_01;

CREATE TABLE IF NOT EXISTS Person
(
    PersonId  INT,
    FirstName VARCHAR(255),
    LastName  VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS Address
(
    AddressId INT,
    PersonId  INT,
    City      VARCHAR(255),
    State     VARCHAR(255)
);

TRUNCATE TABLE Person;
INSERT INTO Person (PersonId, LastName, FirstName)
VALUES (1, 'Wang', 'Allen');

TRUNCATE TABLE Address;
INSERT INTO Address (AddressId, PersonId, City, State)
VALUES (1, 2, 'New York City', 'New York');

-- Решение

SELECT p.FirstName,
       p.LastName,
       a.City,
       a.State
FROM Person p
         LEFT JOIN Address a ON p.PersonId = a.PersonId;