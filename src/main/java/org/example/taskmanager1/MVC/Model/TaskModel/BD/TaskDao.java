package org.example.taskmanager1.MVC.Model.TaskModel.BD;

import org.example.taskmanager1.MVC.Model.TaskModel.Core.Tasks.Task;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.LocalDate;
import java.util.List;

public class TaskDao {


    public Integer saveTask(Task task) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        Integer taskId = null;

        try {
            transaction = session.beginTransaction();
            taskId = (Integer) session.save(task);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
        return taskId;
    }

    public void updateTask(Task task) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();
            session.update(task);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public void deleteTask(Task task) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();
            session.delete(task);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public Task getTaskById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Task task = null;

        try {
            task = session.get(Task.class, id);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
        return task;
    }

    public List<Task> getAllTasks() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Task> tasks = null;

        try {
            tasks = session.createQuery("FROM Task", Task.class).list();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
        return tasks;
    }

    public List<Task> getTasksByDate(LocalDate date) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Task> tasks = null;

        try {
            tasks = session.createQuery("FROM Task WHERE dateOfExecute = :date", Task.class)
                    .setParameter("date", date)
                    .list();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
        return tasks;
    }

    public List<Task> getTasksByCompletionStatus(boolean completed) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Task> tasks = null;

        try {
            tasks = session.createQuery("FROM Task WHERE completed = :completed", Task.class)
                    .setParameter("completed", completed)
                    .list();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
        return tasks;
    }

    public void markTaskAsCompleted(int taskId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();
            Task task = session.get(Task.class, taskId);
            if (task != null) {
                task.setCompleted();
                session.update(task);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
