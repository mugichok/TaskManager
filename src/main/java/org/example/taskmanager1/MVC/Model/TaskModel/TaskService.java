package org.example.taskmanager1.MVC.Model.TaskModel;

import org.example.taskmanager1.MVC.Model.TaskModel.Core.Factory.TaskFactory;
import org.example.taskmanager1.MVC.Model.TaskModel.Core.Factory.TaskType;
import org.example.taskmanager1.MVC.Model.TaskModel.Core.TaskBoard;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class TaskService {

    private int id;

    private TaskBoard taskBoard;

    private List<List<String>> info;

    public TaskService(){

        taskBoard = new TaskBoard();
    }

    public boolean createTask(String type, String name, LocalDate dateOfExecute, LocalTime timeOfExecute, String comment){

        switch (type){
            case "Рабочая задача":
                taskBoard.addTask(TaskFactory.createTask(TaskType.WORKTASK, id++, name, dateOfExecute, timeOfExecute, comment));
                break;

            case "Звонок":
                taskBoard.addTask(TaskFactory.createTask(TaskType.CALL, id++, name, dateOfExecute, timeOfExecute, comment));
                break;

            case "Отдых":
                taskBoard.addTask(TaskFactory.createTask(TaskType.BREAK, id++, name, dateOfExecute, timeOfExecute, comment));
                break;

            case "Обед":
                taskBoard.addTask(TaskFactory.createTask(TaskType.LUNCH, id++, name, dateOfExecute, timeOfExecute, comment));
                break;

            case "Встреча":
                taskBoard.addTask(TaskFactory.createTask(TaskType.MEETING, id++, name, dateOfExecute, timeOfExecute, comment));
                break;
        }
        return true;
    }

    public List<List<String>> getInfo(LocalDate date){
        return info = taskBoard.getInfo(date);
    }

    public void setCompleted(int id){
        taskBoard.setCompleted(id);
        getInfo(taskBoard.getDateTaskForId(id));
    }

    public boolean isCompleted(int id){
        return taskBoard.isCompleted(id);
    }

    public boolean deleteTask(int id){
        return taskBoard.deleteTask(id);
    }

    public void editTask(int id, String newName, LocalDate newDate, LocalTime newTime, String newComment){
        taskBoard.editTask(id, newName, newDate, newTime, newComment);
    }

    @Override
    public String toString() {
        return taskBoard.toString();
    }
}
