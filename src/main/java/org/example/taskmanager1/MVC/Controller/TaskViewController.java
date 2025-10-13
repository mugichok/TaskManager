package org.example.taskmanager1.MVC.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import org.example.taskmanager1.MVC.View.ManagerApplication;
import java.net.URL;
import java.util.ResourceBundle;

public class TaskViewController implements Initializable {
    public Button closePage;
    ManagerApplication application;
    ManagerController controller;
    public Label labelType;
    public Label labelName;
    public Label labelDate;
    public Label labelTime;
    public Label labelComment;
    public Label labelCompleted;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
    }

    public void setApplication(ManagerApplication application){
        this.application = application;
    }

    public void fiilThePage(String name, String type, String date, String time, String comment, String completed){
        labelName.setText(name);
        labelType.setText(type);
        labelDate.setText(date);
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
}
