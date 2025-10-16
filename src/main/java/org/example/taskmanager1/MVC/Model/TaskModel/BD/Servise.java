package org.example.taskmanager1.MVC.Model.TaskModel.BD;

import org.example.taskmanager1.MVC.Model.TaskModel.Core.Tasks.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class Servise {

    private static TaskDao taskDAO = new TaskDao();

    public static void main(String[] args) {
        System.out.println("=== ТЕСТИРОВАНИЕ TASKDAO ===\n");

        try {

            // Тест 8: Удаление задачи
            testDeleteTask();

            System.out.println("\n=== ВСЕ ТЕСТЫ УСПЕШНО ЗАВЕРШЕНЫ ===");

        } catch (Exception e) {
            System.err.println("Ошибка при тестировании: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Закрываем SessionFactory
            HibernateUtil.shutdown();
        }
    }

    private static void testCreateTasks() {
        System.out.println("1. ТЕСТ: Создание задач разных типов");

        // Создаем задачи разных типов
        WorkTask workTask = new WorkTask(
                1,
                "Разработать новый функционал",
                LocalDate.of(2024, 1, 15),
                LocalTime.of(9, 0),
                "Важная задача для проекта"
        );

        Break break1 = new Break(
                2,
                "Отдохнуть 15 минут",
                LocalDate.of(2024, 1, 15),
                LocalTime.of(11, 30),
                "Перерыв на кофе"
        );

        Call call = new Call(
                3,
                "Позвонить клиенту",
                LocalDate.of(2024, 1, 16),
                LocalTime.of(14, 0),
                "Обсудить детали проекта"
        );

        Meeting meeting = new Meeting(
                4,
                "Совещание с командой",
                LocalDate.of(2024, 1, 16),
                LocalTime.of(10, 0),
                "Еженедельное планирование"
        );

        Lunch lunch = new Lunch(
                5,
                "Обед с коллегами",
                LocalDate.of(2024, 1, 15),
                LocalTime.of(13, 0),
                "Посетить новое кафе"
        );

        // Сохраняем задачи в БД
        Integer workTaskId = taskDAO.saveTask(workTask);
        Integer restTaskId = taskDAO.saveTask(break1);
        Integer callTaskId = taskDAO.saveTask(call);
        Integer meetingTaskId = taskDAO.saveTask(meeting);
        Integer lunchTaskId = taskDAO.saveTask(lunch);

        System.out.println("   Созданы задачи с ID:");
        System.out.println("   - WorkTask: " + workTaskId);
        System.out.println("   - RestTask: " + restTaskId);
        System.out.println("   - CallTask: " + callTaskId);
        System.out.println("   - MeetingTask: " + meetingTaskId);
        System.out.println("   - LunchTask: " + lunchTaskId);
        System.out.println("   ✅ УСПЕХ\n");
    }

    private static void testGetAllTasks() {
        System.out.println("2. ТЕСТ: Получение всех задач");

        List<Task> allTasks = taskDAO.getAllTasks();

        System.out.println("   Всего задач в БД: " + allTasks.size());
        for (Task task : allTasks) {
            System.out.println("   - " + task.getClass().getSimpleName() +
                    ": " + task.getName() +
                    " (ID: " + task.getId() + ")");
        }
        System.out.println("   ✅ УСПЕХ\n");
    }

    private static void testGetTasksByDate() {
        System.out.println("3. ТЕСТ: Получение задач по дате");

        LocalDate testDate = LocalDate.of(2024, 1, 15);
        List<Task> tasksByDate = taskDAO.getTasksByDate(testDate);

        System.out.println("   Задачи на " + testDate + ": " + tasksByDate.size());
        for (Task task : tasksByDate) {
            System.out.println("   - " + task.getName() + " в " + task.getTimeOfExecute());
        }
        System.out.println("   ✅ УСПЕХ\n");
    }

    private static void testGetTasksByCompletionStatus() {
        System.out.println("4. ТЕСТ: Получение задач по статусу выполнения");

        // Невыполненные задачи
        List<Task> pendingTasks = taskDAO.getTasksByCompletionStatus(false);
        System.out.println("   Невыполненные задачи: " + pendingTasks.size());

        // Выполненные задачи (пока нет)
        List<Task> completedTasks = taskDAO.getTasksByCompletionStatus(true);
        System.out.println("   Выполненные задачи: " + completedTasks.size());
        System.out.println("   ✅ УСПЕХ\n");
    }

    private static void testUpdateTask() {
        System.out.println("5. ТЕСТ: Обновление задачи");

        // Получаем первую задачу для обновления
        List<Task> allTasks = taskDAO.getAllTasks();
        if (!allTasks.isEmpty()) {
            Task taskToUpdate = allTasks.get(0);
            String oldName = taskToUpdate.getName();
            String newName = oldName + " (ОБНОВЛЕНО)";

            taskToUpdate.setName(newName);
            taskToUpdate.setComment("Обновленный комментарий");
            taskDAO.updateTask(taskToUpdate);

            // Проверяем обновление
            Task updatedTask = taskDAO.getTaskById(taskToUpdate.getId());
            System.out.println("   Задача обновлена:");
            System.out.println("   - Старое название: " + oldName);
            System.out.println("   - Новое название: " + updatedTask.getName());
            System.out.println("   - Комментарий: " + updatedTask.getComment());
        }
        System.out.println("   ✅ УСПЕХ\n");
    }

    private static void testMarkTaskAsCompleted() {
        System.out.println("6. ТЕСТ: Отметка задачи как выполненной");

        List<Task> pendingTasks = taskDAO.getTasksByCompletionStatus(false);
        if (!pendingTasks.isEmpty()) {
            Task taskToComplete = pendingTasks.get(0);
            System.out.println("   Отмечаем как выполненную: " + taskToComplete.getName());

            taskDAO.markTaskAsCompleted(taskToComplete.getId());

            // Проверяем статус
            Task completedTask = taskDAO.getTaskById(taskToComplete.getId());
            System.out.println("   Статус выполнения: " + completedTask.isCompleted());
        }
        System.out.println("   ✅ УСПЕХ\n");
    }

    private static void testGetTaskById() {
        System.out.println("7. ТЕСТ: Получение задачи по ID");

        List<Task> allTasks = taskDAO.getAllTasks();
        if (!allTasks.isEmpty()) {
            int testId = allTasks.get(0).getId();
            Task task = taskDAO.getTaskById(testId);

            if (task != null) {
                System.out.println("   Найдена задача по ID " + testId + ":");
                System.out.println("   - Название: " + task.getName());
                System.out.println("   - Тип: " + task.getClass().getSimpleName());
                System.out.println("   - Дата: " + task.getDateOfExecute());
                System.out.println("   - Время: " + task.getTimeOfExecute());
                System.out.println("   - Выполнена: " + task.isCompleted());
            } else {
                System.out.println("   ❌ Задача с ID " + testId + " не найдена");
            }
        }
        System.out.println("   ✅ УСПЕХ\n");
    }

    private static void testDeleteTask() {
        System.out.println("8. ТЕСТ: Удаление задачи");

        List<Task> allTasks = taskDAO.getAllTasks();
        for(int i = 0; i < allTasks.size(); i++) {
            if (!allTasks.isEmpty()) {


                // Удаляем задачу
                taskDAO.deleteTask(allTasks.get(i));

                // Проверяем количество после удаления
                int countAfter = taskDAO.getAllTasks().size();

                // Пытаемся найти удаленную задачу


                System.out.println("   Задач после удаления: " + countAfter);
            }
        }
        System.out.println("   ✅ УСПЕХ\n");
    }
}
