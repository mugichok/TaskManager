package org.example.taskmanager1.MVC.Model.TaskModel.Core.Factory;

import org.example.taskmanager1.MVC.Model.TaskModel.Core.Tasks.Task;
import java.time.LocalDate;
import java.time.LocalTime;

public class TaskFactory {
    public static Task createTask(TaskType type, int id, String name, LocalDate dateOfExecute, LocalTime timeOfExecute, String comment){
        return type.createTask(id, name, dateOfExecute, timeOfExecute, comment);
    }
}
