package org.example.taskmanager1.MVC.Model.CalendarModel.Core;

import java.time.*;
import java.util.ArrayList;
import java.util.List;

public class CalendarGrid {

    private List<List<DayOfMonth>> daysOfMonth;
    private LocalDate firstDayOfMonth;
    private LocalDate today;
    private LocalDate firstDayOnGrid;

    public CalendarGrid(){
        daysOfMonth = new ArrayList<>();
        today = LocalDate.now();
        firstDayOfMonth = YearMonth.of(today.getYear(), today.getMonth()).atDay(1);
        firstDayOnGrid = getFirstDayOfMonth().with(DayOfWeek.MONDAY);
    }

    public List<List<DayOfMonth>> getDaysOfMonth() {
        return daysOfMonth;
    }

    public LocalDate getFirstDayOfMonth() {
        return firstDayOfMonth;
    }

    public LocalDate getToday() {
        return today;
    }

    public LocalDate getFirstDayOnGrid() {
        return firstDayOnGrid;
    }

    public void setWeeks(List<List<DayOfMonth>> daysOfMonth) {
        this.daysOfMonth = daysOfMonth;
    }

    public void setFirstDayOfMonth(LocalDate firstDayOfMonth) {
        this.firstDayOfMonth = firstDayOfMonth;
    }

    public void setToday(LocalDate today) {
        this.today = today;
    }

    public void setFirstDayOnGrid(LocalDate firstDayOnGrid) {
        this.firstDayOnGrid = firstDayOnGrid;
    }

    public void addWeek(List<DayOfMonth> week){
        daysOfMonth.add(week);
    }
}

