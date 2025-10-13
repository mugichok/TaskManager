package org.example.taskmanager1.MVC.Model.TaskModel.Core.Tasks;


import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class Break extends Task{

    public Break(int id, String name, LocalDate dateOfExecute, LocalTime timeOfExecute, String comment) {
        super(id, name,dateOfExecute, timeOfExecute, comment);
        color = "Blue";
    }

    @Override
    public String toString() {
        return "Перерыв" + super.toString();
    }

    @Override
    public List<String> getInfo() {
        List<String> info = super.getInfo();
        info.add("Отдых");
        info.add(color);
        return info;
    }
}
