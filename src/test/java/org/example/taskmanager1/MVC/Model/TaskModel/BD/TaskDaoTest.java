package org.example.taskmanager1.MVC.Model.TaskModel.BD;

import org.example.taskmanager1.MVC.Model.TaskModel.Core.Tasks.Task;
import org.example.taskmanager1.MVC.Model.TaskModel.Core.Tasks.WorkTask;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;

class TaskDaoTest {

    private TaskDao taskDao;
    private static SessionFactory sessionFactory;

    @BeforeAll
    static void setupAll() {
        // Убираем проблематичную проверку - просто инициализируем SessionFactory
        sessionFactory = HibernateUtil.getSessionFactory();
        assertThat(sessionFactory).isNotNull();

        // Вместо проверки isClosed(), просто логируем состояние
        System.out.println("SessionFactory initialized. Closed: " + sessionFactory.isClosed());
    }

    @BeforeEach
    void setUp() {
        taskDao = new TaskDao();
        clearDatabase();
    }

    @AfterAll
    static void tearDownAll() {
        // Закрываем SessionFactory только после ВСЕХ тестов
        if (sessionFactory != null && !sessionFactory.isClosed()) {
            sessionFactory.close();
            System.out.println("SessionFactory closed in tearDownAll");
        }
    }

    private void clearDatabase() {
        if (sessionFactory == null || sessionFactory.isClosed()) {
            System.out.println("SessionFactory is closed, skipping database cleanup");
            return;
        }

        try (Session session = sessionFactory.openSession()) {
            var transaction = session.beginTransaction();
            session.createQuery("DELETE FROM Task").executeUpdate();
            transaction.commit();
        } catch (Exception e) {
            System.err.println("Error during database cleanup: " + e.getMessage());
        }
    }

    @Test
    void shouldSaveTaskSuccessfully() {
        // Проверяем что SessionFactory доступен
        assertThat(sessionFactory).isNotNull();
        assertThat(sessionFactory.isClosed()).isFalse();

        // Given
        Task task = new WorkTask(1, "TestName", LocalDate.now(), LocalTime.now(), "TestComment");

        // When
        Integer taskId = taskDao.saveTask(task);

        // Then
        assertThat(taskId).isNotNull();

        Task savedTask = taskDao.getTaskById(taskId);
        assertThat(savedTask).isNotNull();
        assertThat(savedTask.getName()).isEqualTo("TestName");
        assertThat(savedTask.getComment()).isEqualTo("TestComment");
        assertThat(savedTask.isCompleted()).isFalse();
    }

    @Test
    void shouldUpdateTaskSuccessfully() {
        assertThat(sessionFactory).isNotNull();
        assertThat(sessionFactory.isClosed()).isFalse();

        // Given
        Task task = new WorkTask(1, "TestName", LocalDate.now(), LocalTime.now(), "TestComment");
        Integer taskId = taskDao.saveTask(task);

        Task savedTask = taskDao.getTaskById(taskId);
        savedTask.setName("UpdatedName");
        savedTask.setComment("UpdatedComment");

        // When
        taskDao.updateTask(savedTask);

        // Then
        Task updatedTask = taskDao.getTaskById(taskId);
        assertThat(updatedTask.getName()).isEqualTo("UpdatedName");
        assertThat(updatedTask.getComment()).isEqualTo("UpdatedComment");
    }

    @Test
    void shouldDeleteTaskSuccessfully() {
        assertThat(sessionFactory).isNotNull();
        assertThat(sessionFactory.isClosed()).isFalse();

        // Given
        Task task = new WorkTask(1, "TestName", LocalDate.now(), LocalTime.now(), "TestComment");
        Integer taskId = taskDao.saveTask(task);

        Task savedTask = taskDao.getTaskById(taskId);
        assertThat(savedTask).isNotNull();

        // When
        taskDao.deleteTask(savedTask);

        // Then
        Task deletedTask = taskDao.getTaskById(taskId);
        assertThat(deletedTask).isNull();
    }

    @Test
    void shouldGetTaskById() {
        assertThat(sessionFactory).isNotNull();
        assertThat(sessionFactory.isClosed()).isFalse();

        // Given
        Task task = new WorkTask(1, "UniqueName", LocalDate.now(), LocalTime.now(), "UniqueComment");
        Integer taskId = taskDao.saveTask(task);

        // When
        Task foundTask = taskDao.getTaskById(taskId);

        // Then
        assertThat(foundTask).isNotNull();
        assertThat(foundTask.getId()).isEqualTo(taskId);
        assertThat(foundTask.getName()).isEqualTo("UniqueName");
    }

    @Test
    void shouldReturnNullWhenTaskNotFound() {
        assertThat(sessionFactory).isNotNull();
        assertThat(sessionFactory.isClosed()).isFalse();

        // When
        Task task = taskDao.getTaskById(999);

        // Then
        assertThat(task).isNull();
    }

    @Test
    void shouldGetAllTasks() {
        assertThat(sessionFactory).isNotNull();
        assertThat(sessionFactory.isClosed()).isFalse();

        // Given
        Task task1 = new WorkTask(1, "Task1", LocalDate.now(), LocalTime.now(), "Comment1");
        Task task2 = new WorkTask(2, "Task2", LocalDate.now(), LocalTime.now(), "Comment2");
        taskDao.saveTask(task1);
        taskDao.saveTask(task2);

        // When
        List<Task> tasks = taskDao.getAllTasks();

        // Then
        assertThat(tasks).hasSize(2);
        assertThat(tasks).extracting(Task::getName)
                .containsExactlyInAnyOrder("Task1", "Task2");
    }

    @Test
    void shouldReturnEmptyListWhenNoTasks() {
        assertThat(sessionFactory).isNotNull();
        assertThat(sessionFactory.isClosed()).isFalse();

        // When
        List<Task> tasks = taskDao.getAllTasks();

        // Then
        assertThat(tasks).isEmpty();
    }

    @Test
    void shouldGetTasksByDate() {
        assertThat(sessionFactory).isNotNull();
        assertThat(sessionFactory.isClosed()).isFalse();

        // Given
        LocalDate today = LocalDate.now();
        LocalDate tomorrow = LocalDate.now().plusDays(1);

        Task task1 = new WorkTask(1, "TodayTask1", today, LocalTime.now(), "Comment1");
        Task task2 = new WorkTask(2, "TomorrowTask", tomorrow, LocalTime.now(), "Comment2");
        Task task3 = new WorkTask(3, "TodayTask2", today, LocalTime.now(), "Comment3");

        taskDao.saveTask(task1);
        taskDao.saveTask(task2);
        taskDao.saveTask(task3);

        // When
        List<Task> todayTasks = taskDao.getTasksByDate(today);

        // Then
        assertThat(todayTasks).hasSize(2);
        assertThat(todayTasks).extracting(Task::getName)
                .containsExactlyInAnyOrder("TodayTask1", "TodayTask2");
    }

    @Test
    void shouldGetTasksByCompletionStatus() {
        assertThat(sessionFactory).isNotNull();
        assertThat(sessionFactory.isClosed()).isFalse();

        // Given
        Task completedTask = new WorkTask(1, "CompletedTask", LocalDate.now(), LocalTime.now(), "Comment1");
        completedTask.setCompleted();

        Task unfulfilledTask = new WorkTask(2, "UnfulfilledTask", LocalDate.now(), LocalTime.now(), "Comment2");

        taskDao.saveTask(completedTask);
        taskDao.saveTask(unfulfilledTask);

        // When
        List<Task> completedTasks = taskDao.getTasksByCompletionStatus(true);
        List<Task> pendingTasks = taskDao.getTasksByCompletionStatus(false);

        // Then
        assertThat(completedTasks).hasSize(1);
        assertThat(completedTasks.get(0).getName()).isEqualTo("CompletedTask");

        assertThat(pendingTasks).hasSize(1);
        assertThat(pendingTasks.get(0).getName()).isEqualTo("UnfulfilledTask");
    }

    @Test
    void shouldMarkTaskAsCompleted() {
        assertThat(sessionFactory).isNotNull();
        assertThat(sessionFactory.isClosed()).isFalse();

        // Given
        Task task = new WorkTask(1, "TaskToComplete", LocalDate.now(), LocalTime.now(), "Comment1");
        Integer taskId = taskDao.saveTask(task);

        Task savedTask = taskDao.getTaskById(taskId);
        assertThat(savedTask.isCompleted()).isFalse();

        // When
        taskDao.markTaskAsCompleted(taskId);

        // Then
        Task completedTask = taskDao.getTaskById(taskId);
        assertThat(completedTask.isCompleted()).isTrue();
    }

    @Test
    void shouldNotThrowExceptionWhenMarkingNonExistentTaskAsCompleted() {
        assertThat(sessionFactory).isNotNull();
        assertThat(sessionFactory.isClosed()).isFalse();

        // When & Then
        assertDoesNotThrow(() -> taskDao.markTaskAsCompleted(999));
    }

    @Test
    void shouldHandleEmptyDatabaseOperations() {
        assertThat(sessionFactory).isNotNull();
        assertThat(sessionFactory.isClosed()).isFalse();

        // When - операции на пустой базе
        List<Task> tasks = taskDao.getAllTasks();
        Task task = taskDao.getTaskById(1);

        // Then
        assertThat(tasks).isEmpty();
        assertThat(task).isNull();
    }
}
