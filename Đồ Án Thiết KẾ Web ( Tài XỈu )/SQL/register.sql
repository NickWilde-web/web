CREATE DATABASE simplebet;
USE simplebet;

CREATE TABLE users (
    id INT IDENTITY(1,1) PRIMARY KEY,
    email VARCHAR(255),
    phone VARCHAR(20) UNIQUE,
    username VARCHAR(100),
    password VARCHAR(255),
    favorite_game VARCHAR(50),
    country VARCHAR(50),
    currency VARCHAR(10),
    language VARCHAR(50)
);