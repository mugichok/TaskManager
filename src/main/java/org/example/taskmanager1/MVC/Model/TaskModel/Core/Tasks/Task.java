package org.example.taskmanager1.MVC.Model.TaskModel.Core.Tasks;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "tasks")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "task_type",                    // Название столбца-дискриминатора
        discriminatorType = DiscriminatorType.STRING)
public abstract class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    protected int id;

    @Column(name = "name", nullable = false, length = 500)
    protected String name;

    @Column(name = "color", length = 50)
    protected String color;

    @Column(name = "comment", length = 1000)
    protected String comment;

    @Column(name = "date_of_execute", nullable = false)
    protected LocalDate dateOfExecute;

    @Column(name = "time_of_execute", nullable = false)
    protected LocalTime timeOfExecute;

    @Column(name = "completed", nullable = false)
    protected boolean completed;

    protected Task(){}

    public Task(int id, String name, LocalDate dateOfExecute, LocalTime timeOfExecute, String comment){
        this.id = id;
        this.name = name;
        this.timeOfExecute = timeOfExecute;
        this.dateOfExecute = dateOfExecute;
        this.completed = false;
        this.comment = comment;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    public String getComment() {
        return comment;
    }

    public LocalDate getDateOfExecute() {
        return dateOfExecute;
    }

    public LocalTime getTimeOfExecute() {
        return timeOfExecute;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public void setDateOfExecute(LocalDate dateOfExecute) {
        this.dateOfExecute = dateOfExecute;
    }

    public void setTimeOfExecute(LocalTime timeOfExecute) {
        this.timeOfExecute = timeOfExecute;
    }

    public void setCompleted() {
        completed = true;
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(!(obj instanceof Task))
            return false;
        return this.id == ((Task) obj).id;
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    public List<String> getInfo(){
        DateTimeFormatter minutesFormatter = DateTimeFormatter.ofPattern("HH:mm");
        List<String> info= new ArrayList<>();
        info.add(name);
        info.add(String.format("%d.%d", dateOfExecute.getMonthValue(), dateOfExecute.getDayOfMonth()));
        info.add(timeOfExecute.format(minutesFormatter));
        if(completed) {
            info.add("Выполнена");
        } else{
            info.add("Не выполнена");
        }
        info.add(comment);
        info.add(Integer.toString(id));
        return info;
    }

    @Override
    public String toString() {
        return String.format("Название: %s, время выполнения: %s, Выполнена: %s, id: %d", name, timeOfExecute.toString(), completed, id);
    }
}
