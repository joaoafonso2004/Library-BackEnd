--liquibase formatted sql
--changeset intern:0002-seed-roles

INSERT INTO roles (name) VALUES ('ADMIN'), ('LIBRARIAN'), ('MEMBER');

--rollback DELETE FROM roles WHERE name IN ('ADMIN', 'LIBRARIAN', 'MEMBER');