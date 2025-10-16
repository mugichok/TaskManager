package org.example.taskmanager1.MVC.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import org.example.taskmanager1.MVC.View.ManagerApplication;

import java.net.URL;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ResourceBundle;

public class EditController implements Initializable {

    private CheckBox box;
    private ManagerApplication application;
    private ManagerController controller;
    private LocalTime time;
    private LocalDate date;
    private LocalDate oldDate;
    private String name;
    private String comment;
    private int id;
    @FXML
    private TextArea newName;
    @FXML
    private TextArea newTime;
    @FXML
    private TextArea newComment;
    @FXML
    private Button editTask;
    @FXML
    private Button cancel;
    @FXML
    private DatePicker newDate;

    public void setCheckBox(CheckBox box){
        this.box = box;
    }

    public void setApplication(ManagerApplication application){
        this.application = application;
    }

    public void setId(int id){
        this.id = id;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }

    public void editTask(ActionEvent actionEvent) {
        controller = application.getManagerController();
        controller.editTask(oldDate, id, getName(), date, getTime(), getComment(), box);
        application.firstPage();
    }

    public void cancelClick(ActionEvent actionEvent) {
        application.firstPage();
    }

    public void setNewDate(ActionEvent actionEvent) {
        date = newDate.getValue();

    }

    public void setOldDate(LocalDate oldDate){
        this.oldDate = oldDate;
    }

    public LocalTime getTime(){
        if(newTime!=null) {
            String timeString = "";
            for (int i = 0; i < newTime.getParagraphs().size(); i++) {
                timeString += newTime.getParagraphs().get(i);
            }
            String[] timeArr = timeString.split(":");
            return time = LocalTime.of(Integer.parseInt(timeArr[0]), Integer.parseInt(timeArr[1]));
        } else{
            return null;
        }
    }

    public String getName(){
        name = "";
        for(int i = 0; i < newName.getParagraphs().size(); i++){
            name += newName.getParagraphs().get(i);
        }
        return name;
    }

    public String getComment(){
        comment = "";
        for(int i = 0; i < newComment.getParagraphs().size(); i++){
            comment += newComment.getParagraphs().get(i);
        }
        return comment;
    }
}
