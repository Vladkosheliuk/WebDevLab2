-- Создаем пользователя vlad и даем ему все права на схему PUBLIC
CREATE USER IF NOT EXISTS vlad PASSWORD '';
GRANT ALL ON SCHEMA PUBLIC TO vlad;

-- Таблица пользователей
CREATE TABLE IF NOT EXISTS users (
                                     id BIGINT PRIMARY KEY,
                                     name VARCHAR(255),
                                     email VARCHAR(255)
);
