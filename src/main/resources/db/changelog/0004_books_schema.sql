--liquibase formatted sql
--changeset intern:0004-books-schema splitStatements:true endDelimiter:;

CREATE TABLE books (
                       id BIGSERIAL PRIMARY KEY,
                       title VARCHAR(255) NOT NULL,
                       isbn VARCHAR(20) UNIQUE NOT NULL,
                       author_id BIGINT NOT NULL REFERENCES authors(id),
                       total_copies INTEGER NOT NULL DEFAULT 1,
                       available_copies INTEGER NOT NULL DEFAULT 1,
                       created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP NOT NULL,
                       updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP NOT NULL
);

CREATE TABLE book_categories (
                                 book_id BIGINT NOT NULL REFERENCES books(id),
                                 category_id BIGINT NOT NULL REFERENCES categories(id),
                                 PRIMARY KEY (book_id, category_id)
);

--rollback DROP TABLE book_categories;
--rollback DROP TABLE books;