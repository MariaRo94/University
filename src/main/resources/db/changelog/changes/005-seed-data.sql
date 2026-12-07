--liquibase formatted sql

--changeset mariarodionova:005-seed-data
--preconditions onFail:MARK_RAN
--precondition-sql-check expectedResult:0 SELECT COUNT(*) FROM discipline
INSERT INTO discipline (id, name, description) VALUES
    (1, 'Математика', 'Высшая математика'),
    (2, 'Программирование', 'Основы Java'),
    (3, 'Физика', 'Общая физика'),
    (4, 'История', 'История России'),
    (5, 'Английский', 'Английский язык');

INSERT INTO teacher (id, first_name, last_name, middle_name, birth_date, gender, discipline_id) VALUES
    (1, 'Ольга', 'Петрова', 'Сергеевна', DATE '1980-03-14', 'FEMALE', 1),
    (2, 'Игорь', 'Смирнов', 'Олегович', DATE '1975-07-02', 'MALE', 2),
    (3, 'Анна', 'Кузнецова', 'Викторовна', DATE '1985-11-21', 'FEMALE', 3),
    (4, 'Дмитрий', 'Соколов', 'Павлович', DATE '1978-01-09', 'MALE', 4),
    (5, 'Елена', 'Волкова', 'Игоревна', DATE '1990-05-30', 'FEMALE', 5);

INSERT INTO student (id, name, last_name, middle_name, date_birth, gender, group_name, course_number, phone_number, email, enrollment_date, is_active) VALUES
    (1, 'Иван', 'Иванов', 'Иванович', DATE '2003-05-12', 'MALE', 'ИВТ-101', 1, '+79000000001', 'ivanov@mail.ru', DATE '2024-09-01', TRUE),
    (2, 'Мария', 'Петрова', 'Сергеевна', DATE '2004-02-18', 'FEMALE', 'ИВТ-101', 1, '+79000000002', 'petrova@mail.ru', DATE '2024-09-01', TRUE),
    (3, 'Алексей', 'Сидоров', 'Дмитриевич', DATE '2002-08-25', 'MALE', 'ИВТ-201', 2, '+79000000003', 'sidorov@ya.ru', DATE '2023-09-01', TRUE),
    (4, 'Ольга', 'Козлова', 'Андреевна', DATE '2003-10-09', 'FEMALE', 'ИВТ-201', 2, '+79000000004', 'kozlova@mail.ru', DATE '2023-09-01', TRUE),
    (5, 'Никита', 'Никитин', 'Олегович', DATE '2001-12-30', 'MALE', 'ПИ-301', 3, '+79000000005', 'nikitin@ya.ru', DATE '2022-09-01', FALSE),
    (6, 'Анна', 'Орлова', 'Игоревна', DATE '2004-06-15', 'FEMALE', 'ПИ-101', 1, '+79000000006', 'orlova@mail.ru', DATE '2024-09-01', TRUE),
    (7, 'Павел', 'Федоров', 'Сергеевич', DATE '2002-04-03', 'MALE', 'ПИ-201', 2, '+79000000007', 'fedorov@ya.ru', DATE '2023-09-01', TRUE),
    (8, 'Екатерина', 'Егорова', 'Павловна', DATE '2003-09-17', 'FEMALE', 'ПИ-201', 2, '+79000000008', 'egorova@mail.ru', DATE '2023-09-01', TRUE),
    (9, 'Сергей', 'Громов', 'Алексеевич', DATE '2001-01-22', 'MALE', 'ПИ-301', 3, '+79000000009', 'gromov@ya.ru', DATE '2022-09-01', TRUE),
    (10, 'Дарья', 'Лебедева', 'Максимовна', DATE '2005-03-11', 'FEMALE', 'ИВТ-101', 1, '+79000000010', 'lebedeva@mail.ru', DATE '2024-09-01', TRUE);

INSERT INTO student_teacher (student_id, teacher_id) VALUES
    (1, 1), (1, 2), (2, 1), (2, 2), (3, 2), (4, 3),
    (5, 4), (6, 5), (7, 2), (8, 1), (9, 4), (10, 5);

SELECT setval(pg_get_serial_sequence('discipline', 'id'), (SELECT MAX(id) FROM discipline));
SELECT setval(pg_get_serial_sequence('teacher', 'id'), (SELECT MAX(id) FROM teacher));
SELECT setval(pg_get_serial_sequence('student', 'id'), (SELECT MAX(id) FROM student));
SELECT setval(pg_get_serial_sequence('student_teacher', 'id'), (SELECT MAX(id) FROM student_teacher));
