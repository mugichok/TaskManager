-- Создание базы данных
CREATE DATABASE task_manager;

-- Подключение к базе данных
\c task_manager;

-- Таблица для основных задач
CREATE TABLE tasks (
    id SERIAL PRIMARY KEY,
    name VARCHAR(500) NOT NULL,
    color VARCHAR(50),
    comment VARCHAR(1000),
    date_of_execute DATE NOT NULL,
    time_of_execute TIME NOT NULL,
    completed BOOLEAN NOT NULL DEFAULT FALSE
);

-- Таблица для рабочих задач
CREATE TABLE work_tasks (
    id INTEGER PRIMARY KEY REFERENCES tasks(id),
    priority_level VARCHAR(50),
    project_name VARCHAR(255)
);

-- Таблица для задач отдыха
CREATE TABLE rest_tasks (
    id INTEGER PRIMARY KEY REFERENCES tasks(id)
);

-- Таблица для звонков
CREATE TABLE call_tasks (
    id INTEGER PRIMARY KEY REFERENCES tasks(id),
    phone_number VARCHAR(20),
    contact_name VARCHAR(255)
);

-- Таблица для встреч
CREATE TABLE meeting_tasks (
    id INTEGER PRIMARY KEY REFERENCES tasks(id),
    location VARCHAR(255),
    participants TEXT
);

-- Таблица для обедов
CREATE TABLE lunch_tasks (
    id INTEGER PRIMARY KEY REFERENCES tasks(id),
    restaurant VARCHAR(255)
);