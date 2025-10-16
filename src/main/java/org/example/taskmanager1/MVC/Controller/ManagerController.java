package org.example.taskmanager1.MVC.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import org.example.taskmanager1.MVC.Model.CalendarModel.CalendarService;
import org.example.taskmanager1.MVC.Model.CalendarModel.Core.DayOfMonth;
import org.example.taskmanager1.MVC.Model.TaskModel.TaskService;
import org.example.taskmanager1.MVC.View.ManagerApplication;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

public class ManagerController implements Initializable {
    public Button applyFilter;
    public ChoiceBox<String> filter;
    @FXML
    private AnchorPane ancorPane;
    @FXML
    private GridPane CalendarGrid;
    private TaskService service ;
    private Button addTask;
    private CalendarService calendarService;
    private Map<String, VBox> mapGrid;
    private ManagerApplication application;
    private Map<CheckBox, List<String>> tasksInfo;
    private String filterValue;
    private List<List<DayOfMonth>> gridDate;
    TaskViewController taskViewController;


    public ManagerController(){
        service = new TaskService();
        calendarService = new CalendarService();
        mapGrid = new HashMap<>();
        tasksInfo = new HashMap<>();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources){
        service = new TaskService();
        mapGrid = new HashMap<>();
        calendarService = new CalendarService();
        application = new ManagerApplication();
        fillChoiseBox();
        fillTheGrid();
    }

    @FXML
    public void onButtonClick() throws IOException {
        application.pageCreate();
    }

    public void setApplication(ManagerApplication application){
        this.application = application;
    }

    public void setTaskViewController(TaskViewController taskViewController){
        this.taskViewController = taskViewController;
    }

    public TaskService getService(){
        return service;
    }

    private void fillTheGrid(){
        gridDate = calendarService.fillTheArr();
        List<String> dates = new ArrayList<>();
        int x = 0;
        Label label;
        VBox vbox;

        for(int i = 0; i < 5; i++){
            for(int j = 0; j < 7; j++){
                dates.add(gridDate.get(i).get(j).getDate().getDayOfMonth() + "." + gridDate.get(i).get(j).getDate().getMonthValue());
            }
        }

        for(int i = 1; i < 6; i++){
            for(int j = 1; j < 8; j++){
                vbox = new VBox();
                label = new Label(dates.get(x));
                label.setPadding(new Insets(1,1,1,1));
                Font myFont = new Font("Arial", 11);
                label.setFont(myFont);
                mapGrid.put(dates.get(x), vbox);
                x++;
                CalendarGrid.add(label, j,i);
                GridPane.setHalignment(label, HPos.RIGHT);
                GridPane.setValignment(label, VPos.TOP);
                CalendarGrid.add(vbox, j,i);
                fillTheCell(gridDate.get(i-1).get(j-1).getDate());
            }
        }
    }

    public void fillTheCell(LocalDate dateOfTask){
        String date = String.format(dateOfTask.getDayOfMonth()+"."+dateOfTask.getMonthValue());
        VBox vbox = mapGrid.get(date);
        vbox.getChildren().clear();
        CheckBox box;
        if(!service.getInfo(dateOfTask).isEmpty()) {
            for (List<String> list : service.getInfo(dateOfTask)) {
                box = createCheckBox(dateOfTask, list.get(2), list.get(6));
                vbox.getChildren().add(box);
            }
        }
    }

    public void fillTheCellCompleted(LocalDate dateOfTask, boolean bool){
        String date = String.format(dateOfTask.getDayOfMonth()+"."+dateOfTask.getMonthValue());
        VBox vbox = mapGrid.get(date);
        vbox.getChildren().clear();

        CheckBox box;
        if(!service.getInfo(dateOfTask).isEmpty()) {
            for (List<String> list : service.getInfo(dateOfTask)) {
                if(service.isCompleted(Integer.parseInt(list.get(5))) && bool) {
                    box = createCheckBox(dateOfTask, list.get(2), list.get(6));
                    vbox.getChildren().add(box);
                } else if(!service.isCompleted(Integer.parseInt(list.get(5))) && !bool){
                    box = createCheckBox(dateOfTask, list.get(2), list.get(6));
                    vbox.getChildren().add(box);
                }
            }
        }
    }

    public void fillTheType(LocalDate dateOfTask, String type){
        String date = String.format(dateOfTask.getDayOfMonth()+"."+dateOfTask.getMonthValue());
        VBox vbox = mapGrid.get(date);
        if(!vbox.getChildren().isEmpty()) {
            vbox.getChildren().clear();
        }
        CheckBox box;
        if(!service.getInfo(dateOfTask).isEmpty()) {
            for (List<String> list : service.getInfo(dateOfTask)) {
                if(list.get(6).equals(type)) {
                    box = createCheckBox(dateOfTask, list.get(2), list.get(6));
                    vbox.getChildren().add(box);
                }
            }
        }
    }


    public void addTask(String type, String name, LocalDate dateOfExecute, LocalTime timeOfExecute, String comment){
        service.createTask(type, name, dateOfExecute, timeOfExecute, comment);
        fillTheCell(dateOfExecute);
    }

    public CheckBox createCheckBox(LocalDate date, String time, String type){
        CheckBox box = new CheckBox(time + " " + type);
        for(List<String> list : service.getInfo(date)){
            if(list.get(2).equals(time) && list.get(6).equals(type)){
                box = new CheckBox(list.get(2)+ " " +list.get(6));
                box.setSelected(service.isCompleted(Integer.parseInt(list.get(5))));
                Font checkBoxFont = Font.font("Sitka Banner", FontWeight.NORMAL, 8);
                box.setFont(checkBoxFont);
                box.setPrefWidth(130);
                box.setPrefHeight(5);
                box.setMaxHeight(5);
                box.setMaxWidth(130);
                box.setTextFill(Color.web(list.get(7)));
                box.setAlignment(Pos.TOP_LEFT);
                box.setPadding(new Insets(2, 1, 1, 1));
                box.setOnMouseClicked(event  -> {
                    List<String> info;
                    if (event.getButton() == MouseButton.SECONDARY) {
                        try {
                            System.out.println(tasksInfo.get((CheckBox) event.getSource()));
                            info = tasksInfo.get((CheckBox) event.getSource());
                            application.taskView(info.get(0),info.get(6), date, info.get(2),info.get(4),info.get(3), Integer.parseInt(info.get(5)), (CheckBox) event.getSource());
                            application.getTaskViewController().setController(this);
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    }
                    if (event.getButton() == MouseButton.PRIMARY) {
                        info = tasksInfo.get((CheckBox) event.getSource());
                        info.set(3,"Выполнена");
                        service.setCompleted(Integer.parseInt(info.get(5)));
                    }
                });
                createCouple(box, list);
            }
        }
        return box;
    }

    public void createCouple(CheckBox box, List<String> list){
        tasksInfo.put(box, list);
    }

    public boolean deleteTask(int id, LocalDate dateOfTask){
        if(service.deleteTask(id)) {
            fillTheCell(dateOfTask);
            return true;
        } else{
            return false;
        }
    }

    public boolean editTask(LocalDate oldDate, int id, String newName, LocalDate newDate, LocalTime newTime, String newComment, CheckBox box){
        service.editTask(id, newName, newDate, newTime, newComment);
        fillTheCell(oldDate);
        fillTheCell(newDate);
        return false;
    }

    public void fillChoiseBox(){

        ObservableList<String> options = FXCollections.observableArrayList(
                "Без фильтра", "Выполненные", "Невыполненные", "Рабочая задача", "Отдых", "Звонок", "Обед", "Встреча"
        );
        filter.getItems().addAll(options);
        filter.setValue("выберите тип");
        filter.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> {
                    filterValue = newValue;
                }
        );
    }

    public void applyFilter(ActionEvent actionEvent) {
        for(int i = 1; i < 6; i++){
            for(int j = 1; j < 8; j++){
                if(filterValue == null || filterValue.equals("Без фильтра")){
                    fillTheCell(gridDate.get(i-1).get(j-1).getDate());
                } else if(filterValue.equals("Выполненные")){
                    fillTheCellCompleted(gridDate.get(i-1).get(j-1).getDate(), true);
                } else if (filterValue.equals("Невыполненные")) {
                    fillTheCellCompleted(gridDate.get(i-1).get(j-1).getDate(), false);
                } else {
                    fillTheType(gridDate.get(i-1).get(j-1).getDate(), filterValue);
                }
            }
        }
    }
}