package org.example.taskmanager1.MVC.Model.TaskModel.Core.Factory;

import org.example.taskmanager1.MVC.Model.TaskModel.Core.Tasks.*;
import java.time.LocalDate;
import java.time.LocalTime;

public enum TaskType {

    BREAK{
        @Override
        public Task createTask(int id, String name, LocalDate dateofExecute, LocalTime timeOfExecute, String comment){
            return new Break(id, name,dateofExecute, timeOfExecute, comment);
        }
    },
    CALL{
        @Override
        public Task createTask(int id, String name, LocalDate dateofExecute, LocalTime timeOfExecute, String comment){
            return new Call(id, name,dateofExecute, timeOfExecute, comment);
        }
    },
    LUNCH{
        @Override
        public Task createTask(int id, String name, LocalDate dateofExecute, LocalTime timeOfExecute, String comment){
            return new Lunch(id, name,dateofExecute, timeOfExecute, comment);
        }
    },
    MEETING{
        @Override
        public Task createTask(int id, String name, LocalDate dateofExecute, LocalTime timeOfExecute, String comment){
            return new Meeting(id, name,dateofExecute, timeOfExecute, comment);
        }
    },
    WORKTASK{
        @Override
        public Task createTask(int id, String name, LocalDate dateofExecute, LocalTime timeOfExecute, String comment){
            return new WorkTask(id, name,dateofExecute, timeOfExecute, comment);
        }
    };

    public abstract Task createTask(int id, String name, LocalDate dateOfExecute, LocalTime timeOfExecute,String comment);
}
