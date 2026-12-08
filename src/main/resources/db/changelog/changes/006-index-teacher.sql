--liquibase formatted sql

--changeset mariarodionova:006-index-teacher
CREATE INDEX IF NOT EXISTS idx_teacher_discipline_id ON teacher (discipline_id);
