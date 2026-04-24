CREATE TABLE persons (
                         person_id SERIAL PRIMARY KEY,
                         name VARCHAR(50) NOT NULL,
                         surname VARCHAR(50) NOT NULL,
                         age INT NOT NULL,
                         city VARCHAR(50) NOT NULL
);