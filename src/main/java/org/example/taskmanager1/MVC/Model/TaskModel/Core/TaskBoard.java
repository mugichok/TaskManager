package org.example.taskmanager1.MVC.Model.TaskModel.Core;

import org.example.taskmanager1.MVC.Model.TaskModel.BD.TaskDao;
import org.example.taskmanager1.MVC.Model.TaskModel.Core.Tasks.Task;
import org.example.taskmanager1.MVC.Model.TaskModel.TaskService;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class TaskBoard {

    private TreeSet<Task> taskBoard;
    private TaskDao dao;
    public TreeSet<Task> tasks;

    public TaskBoard(){

        dao = new TaskDao();
        List<Task> daotasks = dao.getAllTasks();
        taskBoard = new TreeSet<>((o1, o2) -> {
            int timeCompare = o1.getTimeOfExecute().compareTo(o2.getTimeOfExecute());
            if (timeCompare == 0) {
                int dateCompare = o1.getDateOfExecute().compareTo(o2.getDateOfExecute());
                if(dateCompare == 0){
                    return Integer.compare(o1.getId(), o2.getId());
                }
                return dateCompare;
            }
            return timeCompare;
        });
        taskBoard.addAll(daotasks);
    }

    public boolean addTask(Task task){
        taskBoard.add(task);
        dao.saveTask(task);
        return true;
    }

    public boolean deleteTask(int id){
        dao.deleteTask(getTaskForId(id));
        return taskBoard.remove(getTaskForId(id));
    }

    public boolean editDate(int id, LocalDate newDate){
        for(Task t : taskBoard){
            if(getTaskForId(id).equals(t)){
                t.setDateOfExecute(newDate);
                return true;
            }
        }
        return false;
    }

    public boolean editTime(int id, LocalTime newTime){
        for(Task t : taskBoard){
            if(getTaskForId(id).equals(t)){
                t.setTimeOfExecute(newTime);
                return true;
            }
        }
        return false;
    }

    public boolean editComment(int id, String newComment){
        for(Task t : taskBoard){
            if(getTaskForId(id).equals(t)){
                t.setComment(newComment);
                return true;
            }
        }
        return false;
    }

//    public List<Task> getTasks(){
//        return tasks;
//    }

    public boolean editName(int id, String newName){
        for(Task t : taskBoard){
            if(getTaskForId(id).equals(t)){
                t.setName(newName);
                return true;
            }
        }
        return false;
    }

    public void editTask(int id, String newName, LocalDate newDate, LocalTime newTime, String newComment){
        if(newName != null) editName(id,newName);
        if(newComment != null) editComment(id,newComment);
        if(newDate != null) editDate(id,newDate);
        if(newTime != null) editTime(id,newTime);
        dao.updateTask(getTaskForId(id));
    }

    public List<List<String>> getInfo(LocalDate date){
        List<List<String>> tasksOfDay = new ArrayList<>();
        for(Task t : taskBoard){
            if(t.getDateOfExecute().equals(date)){
                tasksOfDay.add(t.getInfo());
            }
        }
        return tasksOfDay;
    }

    public void setCompleted(int id){
        for(Task t : taskBoard){
            if(t.getId() == id){
                t.setCompleted();
                dao.updateTask(t);
            }
        }
    }

    public LocalDate getDateTaskForId(int id){
        for(Task t : taskBoard) {
            if (t.getId() == id) {
                return t.getDateOfExecute();
            }
        }
        return null;
    }

    private Task getTaskForId(int id){
        for(Task t : taskBoard) {
            if (t.getId() == id) {
                return t;
            }
        }
        return null;
    }

    public boolean isCompleted(int id){
        return getTaskForId(id).isCompleted();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for(Task t : taskBoard){
            sb.append(t.toString() + "\n");
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        TaskBoard board= new TaskBoard();
        System.out.println(board.taskBoard);
    }
}

