package org.example.taskmanager1.MVC.Model.TaskModel.Core.Tasks;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Entity
@DiscriminatorValue("CALL")
public class Call extends Task{
    public Call(int id, String name, LocalDate dateOfExecute, LocalTime timeOfExecute, String comment) {
        super(id, name,dateOfExecute, timeOfExecute, comment);
        color = "Green";
    }

    protected Call(){}

    @Override
    public String toString() {
        return "Звонок" + super.toString();
    }

    @Override
    public List<String> getInfo() {
        List<String> info = super.getInfo();
        info.add("Звонок");
        info.add(color);
        return info;
    }
}
