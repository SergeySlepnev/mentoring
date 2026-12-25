/**
    Напишите SQL-запрос, который вернёт все повторяющиеся email (по крайней мере встречающиеся дважды):
 */

CREATE SCHEMA IF NOT EXISTS task_04;

SET SEARCH_PATH TO task_04;

CREATE TABLE IF NOT EXISTS Person
(
    Id    INT,
    Email VARCHAR(255)
);

TRUNCATE TABLE Person;

INSERT INTO Person (Id, Email)
VALUES ('1', 'a@b.com');

INSERT INTO Person (Id, Email)
VALUES ('2', 'c@d.com');

INSERT INTO Person (Id, Email)
VALUES ('3', 'a@b.com');

-- Решение

SELECT Email
FROM Person
GROUP BY Email
HAVING COUNT(Email) > 1;