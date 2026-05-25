--liquibase formatted sql
--changeset intern:0005-loans-schema splitStatements:true endDelimiter:;

CREATE TABLE loans (
                       id BIGSERIAL PRIMARY KEY,
                       book_id BIGINT NOT NULL REFERENCES books(id),
                       user_id BIGINT NOT NULL REFERENCES users(id),
                       loan_date TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP NOT NULL,
                       due_date TIMESTAMP WITH TIME ZONE NOT NULL,
                       return_date TIMESTAMP WITH TIME ZONE,
                       status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
                       created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP NOT NULL,
                       updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP NOT NULL
);

--rollback DROP TABLE loans;