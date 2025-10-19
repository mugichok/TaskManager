package org.example.taskmanager1.MVC.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import org.example.taskmanager1.MVC.View.ManagerApplication;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ResourceBundle;

public class CreateTaskController implements Initializable {
    public LocalDate date;
    public DatePicker datePicker;
    public AnchorPane anchorPane;
    @FXML
    private TextArea nameOfTask;
    private Button addTaskButton;
    @FXML
    private TextArea timeOfTask;
    @FXML
    private TextArea commentOfTask;
    private String type;
    @FXML
    private ChoiceBox<String> typeOfTask;
    @FXML
    private Button addTask;
    @FXML
    private Button cancel;
    private ManagerApplication application;

    public void setApplication(ManagerApplication application){
        this.application = application;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        fillChoiseBox();
    }

    public void fillChoiseBox(){

        ObservableList<String> options = FXCollections.observableArrayList(
                "Рабочая задача", "Отдых", "Звонок", "Обед", "Встреча"
        );
        typeOfTask.getItems().addAll(options);
        typeOfTask.setValue("выберите тип");
        typeOfTask.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> {
                    type = newValue;
                }
        );
    }

    public String getNameOfTask(){
        String name = "";
        for(int i = 0; i < nameOfTask.getParagraphs().size(); i++){
            name += nameOfTask.getParagraphs().get(i);
        }
        return name;
    }

    public void choiseDate(ActionEvent actionEvent) {
        date = datePicker.getValue();
    }

    public LocalTime getLocalTime(){
        String time = "";
        for(int i = 0; i < timeOfTask.getParagraphs().size(); i++){
            time += timeOfTask.getParagraphs().get(i);
        }
        String[] timeArr = time.split(":");
        try {
            return LocalTime.of(Integer.parseInt(timeArr[0]), Integer.parseInt(timeArr[1]));
        } catch (NumberFormatException e){
            e.printStackTrace();
            return null;
        }
    }

    public String getCommentOfTask(){
        String comment = "";
        for(int i = 0; i < commentOfTask.getParagraphs().size(); i++){
            comment += commentOfTask.getParagraphs().get(i);
        }
        return comment;
    }

    @FXML
    public void addTaskClick(ActionEvent actionEvent) {
        if(getLocalTime() != null) {
            application.getManagerController().addTask(type, getNameOfTask(), date, getLocalTime(), getCommentOfTask());
            application.firstPage();
        } else {
            Label label = new Label("Вы ввели не существующйю дату!");
            label.setAlignment(Pos.BOTTOM_CENTER);
            label.setPadding(new Insets(0,0,50,0));
            anchorPane.getChildren().add(label);
        }
    }

    public void cancelClick(ActionEvent actionEvent) {
        application.firstPage();
    }
}
