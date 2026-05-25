--liquibase formatted sql
--changeset intern:0006-add-password-to-users splitStatements:true endDelimiter:;

ALTER TABLE users
    ADD COLUMN password VARCHAR(255);

--rollback ALTER TABLE users DROP COLUMN password;