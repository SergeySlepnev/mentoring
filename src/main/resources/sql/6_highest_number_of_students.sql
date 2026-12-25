/**
  Выведите все курсы (class), в которых учится пять и более студентов.
 */

CREATE SCHEMA IF NOT EXISTS task_06;

SET SEARCH_PATH TO task_06;

CREATE TABLE IF NOT EXISTS courses
(
    student VARCHAR(255),
    class   VARCHAR(255)
);

TRUNCATE TABLE courses;

INSERT INTO courses (student, class)
VALUES ('A', 'Math');

INSERT INTO courses (student, class)
VALUES ('B', 'English');

INSERT INTO courses (student, class)
VALUES ('C', 'Math');

INSERT INTO courses (student, class)
VALUES ('D', 'Biology');

INSERT INTO courses (student, class)
VALUES ('E', 'Math');

INSERT INTO courses (student, class)
VALUES ('F', 'Computer');

INSERT INTO courses (student, class)
VALUES ('G', 'Math');

INSERT INTO courses (student, class)
VALUES ('H', 'Math');

INSERT INTO courses (student, class)
VALUES ('I', 'Math');

-- Решение

SELECT class
FROM courses
GROUP BY class
HAVING COUNT(DISTINCT student) >= 5;