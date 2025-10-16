package org.example.taskmanager1.MVC.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import org.example.taskmanager1.MVC.View.ManagerApplication;
import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class TaskViewController implements Initializable {
    public TextArea comment;
    private CheckBox box;
    public Button eidt;
    @FXML
    private Button closePage;
    @FXML
    private Button deleteTask;
    @FXML
    private Label labelType;
    @FXML
    private Label labelName;
    @FXML
    private Label labelDate;
    @FXML
    private Label labelTime;
    @FXML
    private Label labelComment;
    @FXML
    private Label labelCompleted;
    private ManagerApplication application;
    private ManagerController controller;
    private int id;
    private LocalDate dateOfTask;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
    }

    public void setCheckBox(CheckBox box){
        this.box = box;
    }

    public void setApplication(ManagerApplication application){
        this.application = application;
    }

    public void fiilThePage(String name, String type, LocalDate dateOfTask, String time, String comment, String completed, int id){
        this.id = id;
        this.dateOfTask = dateOfTask;
        labelName.setText(name);
        labelType.setText(type);
        labelDate.setText(dateOfTask.toString());
        labelTime.setText(time);
        labelComment.setText(comment);
        labelCompleted.setText(completed);

    }

    public void setController(ManagerController controller){
        this.controller = controller;
    }

    public void closePage(ActionEvent actionEvent) {
        application.firstPage();
    }

    public void deleteTask(ActionEvent actionEvent) {
        controller.deleteTask(id, dateOfTask);
        application.firstPage();
    }

    public void edit(ActionEvent actionEvent) {
        application.editView(dateOfTask, id, box);
    }
}
