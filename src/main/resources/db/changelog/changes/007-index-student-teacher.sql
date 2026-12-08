--liquibase formatted sql

--changeset mariarodionova:007-index-student-teacher
CREATE INDEX IF NOT EXISTS idx_student_teacher_teacher_id ON student_teacher (teacher_id);
