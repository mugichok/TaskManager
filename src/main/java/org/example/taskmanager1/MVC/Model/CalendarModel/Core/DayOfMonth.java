package org.example.taskmanager1.MVC.Model.CalendarModel.Core;

import java.time.LocalDate;

public class DayOfMonth {
    private LocalDate date;
    private boolean toDay;

    public DayOfMonth(LocalDate date, boolean toDay){
        this.date = date;
        this.toDay = toDay;
    }

    public LocalDate getDate() {
        return date;
    }

    public boolean isToDay() {
        return toDay;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setToDay(boolean toDay) {
        this.toDay = toDay;
    }

    public String getDayNumber(){
        return date != null ? String.valueOf(date.getDayOfMonth()) : "";
    }
}
