package org.example.taskmanager1.MVC.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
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
import java.time.format.DateTimeFormatter;
import java.util.*;

public class ManagerController implements Initializable {
    public AnchorPane ancorPane;
    public VBox vbox;
    public StackPane parentStack;
    public Button adtask2;
    private Label label1;
    @FXML
    private GridPane CalendarGrid;
    private TaskService service ;
    private Button addTask;
    private CalendarService calendarService;
    private Map<String, VBox> mapGrid;
    private ManagerApplication application;
    private Map<CheckBox, List<String>> tasksInfo;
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

    private void updateInfo(){
        label1.setText(service.toString());
    }

    private void fillTheGrid(){

        List<List<DayOfMonth>> gridDate = calendarService.fillTheArr();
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
                label.setPadding(new Insets(1,5,1,1));
                mapGrid.put(dates.get(x), vbox);
                CalendarGrid.add(label, j,i);
                CalendarGrid.add(vbox, j,i);
                GridPane.setHalignment(label, HPos.RIGHT);    // Горизонтальное
                GridPane.setValignment(label, VPos.TOP);
                x++;
            }
        }
    }

    public void addTask(String type, String name, LocalDate dateOfExecute, LocalTime timeOfExecute, String comment){
        DateTimeFormatter minutesFormatter = DateTimeFormatter.ofPattern("HH:mm");
        service.createTask(type, name, dateOfExecute, timeOfExecute, comment);
        String date = String.format(dateOfExecute.getDayOfMonth() + "." + dateOfExecute.getMonthValue());
        VBox vbox = mapGrid.get(date);

        // Всегда очищаем и пересоздаем ВСЕ CheckBox для этой даты
        vbox.getChildren().clear();

        // Создаем CheckBox для КАЖДОЙ задачи на эту дату
        for (List<String> taskInfo : service.getInfo(dateOfExecute)) {
            LocalDate taskDate = LocalDate.of(2025,
                    Integer.parseInt(taskInfo.get(1).split("\\.")[0]),
                    Integer.parseInt(taskInfo.get(1).split("\\.")[1]));

            CheckBox box = createCheckBox(taskDate, taskInfo.get(2), taskInfo.get(6), taskInfo.get(3));
            vbox.getChildren().add(box);
        }
    }

    public CheckBox createCheckBox(LocalDate date, String time, String type, String completed){
        // Сразу создаем CheckBox с нужными параметрами
        CheckBox box = new CheckBox(time + " " + type);

        // Находим информацию для ЭТОГО конкретного CheckBox
        List<String> taskInfo = findTaskInfo(date, time, type);

        if (taskInfo != null) {
            // Настройка внешнего вида
            boolean isCompleted = service.isCompleted(Integer.parseInt(taskInfo.get(5)));
            box.setSelected(isCompleted);

            Font sitkaFont = Font.font("Sitka Banner", FontWeight.NORMAL, 8);
            box.setFont(sitkaFont);
            box.setPrefWidth(130);
            box.setPrefHeight(5);
            box.setMaxHeight(5);
            box.setMaxWidth(130);
            box.setStyle("-fx-text-fill: blue;");
            box.setAlignment(Pos.TOP_LEFT);
            box.setPadding(new Insets(4, 1, 1, 1));

            // Создаем копию списка для этого конкретного CheckBox
            List<String> infoCopy = new ArrayList<>(taskInfo);

            // Обработчик событий
            box.setOnMouseClicked(event -> {
                if (event.getButton() == MouseButton.SECONDARY) {
                    try {
                        application.taskView(infoCopy.get(0), infoCopy.get(6), infoCopy.get(1),
                                infoCopy.get(2), infoCopy.get(4), infoCopy.get(3));
                        application.getTaskViewController().setController(this);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
                if (event.getButton() == MouseButton.PRIMARY) {
                    service.setCompleted(Integer.parseInt(infoCopy.get(5)));
                    // Обновляем статус в интерфейсе
                    box.setSelected(true);
                }
            });

            // Сохраняем связь
            tasksInfo.put(box, infoCopy);
        }

        return box;
    }

    // Вспомогательный метод для поиска информации о задаче
    private List<String> findTaskInfo(LocalDate date, String time, String type) {
        for (List<String> list : service.getInfo(date)) {
            if (list.get(2).equals(time) && list.get(6).equals(type)) {
                return list;
            }
        }
        return null;
    }

    public void createCouple(CheckBox box, List<String> list){
        tasksInfo.put(box, list);
    }

    @FXML
    public void adtask2(ActionEvent actionEvent) throws IOException {
    }
}