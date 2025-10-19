package org.example.taskmanager1.MVC.Model.TaskModel.Core.Tasks;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Entity
@DiscriminatorValue("LUNCH")
public class Lunch extends Task{
    public Lunch(int id, String name, LocalDate dateOfExecute, LocalTime timeOfExecute, String comment) {
        super(id, name,dateOfExecute, timeOfExecute, comment);
        color = "Violet";
    }

    protected Lunch(){}

    @Override
    public String toString() {
        return "Обед" + super.toString();
    }

    @Override
    public List<String> getInfo() {
        List<String> info = super.getInfo();
        info.add("Обед");
        info.add(color);
        return info;
    }
}
