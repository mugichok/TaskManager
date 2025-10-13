package org.example.taskmanager1.MVC.Model.TaskModel.Core;

import org.example.taskmanager1.MVC.Model.TaskModel.Core.Tasks.Task;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

public class TaskBoard {

    private TreeSet<Task> taskBoard;

    public TaskBoard(){
        taskBoard = new TreeSet<>((o1, o2) -> o1.getTimeOfExecute().compareTo(o2.getTimeOfExecute()));
    }

    public boolean addTask(Task task){
        return taskBoard.add(task);
    }

    public boolean deleteTask(Task task){
        return taskBoard.remove(task);
    }

    public boolean updateTime(Task task, LocalDate newDate, LocalTime newTime){
        for(Task t : taskBoard){
            if(task.equals(t)){
                t.setDateOfExecute(newDate);
                t.setTimeOfExecute(newTime);
                return true;
            }
        }
        return false;
    }

    public boolean updateComment(Task task, String newName){
        for(Task t : taskBoard){
            if(task.equals(t)){
                t.setName(newName);
                return true;
            }
        }
        return false;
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
}

