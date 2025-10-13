package org.example.taskmanager1.MVC.Model.TaskModel.Core.Tasks;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public abstract class Task {

    protected int id;

    protected String name;
    protected String color;
    protected String comment;
    protected LocalDate dateOfExecute;
    protected LocalTime timeOfExecute;
    protected boolean completed;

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
        return String.format("Название: %s, время выполнения: %s, Выполнена: %s", name, timeOfExecute.toString(), completed);
    }
}
