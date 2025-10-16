package org.example.taskmanager1.MVC.Model.TaskModel.BD;

import java.sql.Connection;
import java.sql.DriverManager;

public class Srevice1 {
    public static void main(String[] args) {
    System.out.println("=== ПРОСТОЙ ТЕСТ ПОДКЛЮЧЕНИЯ К POSTGRESQL ===");

    String url = "jdbc:postgresql://localhost:5432/taskManager";
    String user = "postgres";
    String password = "ololopnmbzas32"; // ЗАМЕНИТЕ на ваш пароль

        try (Connection connection = DriverManager.getConnection(url, user, password)) {
        System.out.println("✅ УСПЕХ: Подключение к PostgreSQL установлено");
        System.out.println("База данных: " + connection.getCatalog());
        System.out.println("Версия PostgreSQL: " + connection.getMetaData().getDatabaseProductVersion());
    } catch (Exception e) {
        System.err.println("❌ ОШИБКА: Не удалось подключиться к PostgreSQL");
        System.err.println("URL: " + url);
        System.err.println("Ошибка: " + e.getMessage());
        System.err.println("\nВозможные решения:");
        System.err.println("1. Убедитесь, что PostgreSQL запущен");
        System.err.println("2. Проверьте пароль пользователя postgres");
        System.err.println("3. Убедитесь, что база данных 'task_manager' существует");
        System.err.println("4. Проверьте, что порт 5432 доступен");
    }
}}
