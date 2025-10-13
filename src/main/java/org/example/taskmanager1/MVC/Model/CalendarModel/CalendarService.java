package org.example.taskmanager1.MVC.Model.CalendarModel;

import org.example.taskmanager1.MVC.Model.CalendarModel.Core.CalendarGrid;
import org.example.taskmanager1.MVC.Model.CalendarModel.Core.DayOfMonth;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CalendarService {

    private CalendarGrid grid;
    private LocalDate firstDayOnGrid;
    private LocalDate firstDayOfMonth;

    public CalendarService(){
        grid = new CalendarGrid();

         firstDayOnGrid = grid.getFirstDayOnGrid();
         firstDayOfMonth = grid.getFirstDayOfMonth();
    }

    public LocalDate findFirstDayOnGrid(){

        if(firstDayOnGrid.isAfter(firstDayOfMonth)){
            firstDayOnGrid.minusDays(1);
        }
        return firstDayOnGrid;
    }

    public List<List<DayOfMonth>> fillTheArr() {
        List<DayOfMonth> currentWeek = new ArrayList<>();

        firstDayOnGrid = findFirstDayOnGrid();

        for (int i = 0; i < 35; i++) {
            boolean isToday = firstDayOnGrid.equals(grid.getToday());
            DayOfMonth cell = new DayOfMonth(firstDayOnGrid, isToday);
            currentWeek.add(cell);

            if (currentWeek.size() == 7) {
                grid.addWeek(new ArrayList<>(currentWeek));
                currentWeek.clear();
            }
            firstDayOnGrid = firstDayOnGrid.plusDays(1);
        }
        return grid.getDaysOfMonth();
    }
}
