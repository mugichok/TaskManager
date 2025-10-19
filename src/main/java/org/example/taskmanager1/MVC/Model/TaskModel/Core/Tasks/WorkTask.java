package org.example.taskmanager1.MVC.Model.TaskModel.Core.Tasks;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Entity
@DiscriminatorValue("WORKTASK")
public class WorkTask extends Task{
    public WorkTask(int id, String name, LocalDate dateOfExecute, LocalTime timeOfExecute, String comment) {
        super(id, name,dateOfExecute, timeOfExecute, comment);
        color = "Orange";
    }

    protected WorkTask(){}

    @Override
    public String toString() {
        return "Рабочая задача" + super.toString();
    }

    @Override
    public List<String> getInfo() {
        List<String> info = super.getInfo();
        info.add("Рабочая задача");
        info.add(color);
        return info;
    }
}
