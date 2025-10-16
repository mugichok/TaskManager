package org.example.taskmanager1.MVC.View;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import org.example.taskmanager1.MVC.Controller.CreateTaskController;
import org.example.taskmanager1.MVC.Controller.EditController;
import org.example.taskmanager1.MVC.Controller.ManagerController;
import org.example.taskmanager1.MVC.Controller.TaskViewController;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Objects;

public class ManagerApplication extends Application {

    private Stage stage;
    private StackPane rootContainer;
    private FXMLLoader fxmlLoader;
    private Parent firstPage;
    private ManagerController controller;
    private TaskViewController taskViewController;
    private EditController editController;


    public ManagerController getManagerController(){

        return controller;
    }

    public TaskViewController getTaskViewController(){

        return taskViewController;
    }

    @Override
    public void start(Stage stage) throws IOException {
        this.stage = stage;
        rootContainer = new StackPane();
        firstPage();
        Scene scene = new Scene(rootContainer, 1200, 675);
        stage.setTitle("Task Manager!");
        stage.getIcons().add(new Image(Objects.requireNonNull(this.getClass().getResourceAsStream("/images/taskManagerIcon.png"))));
        stage.setScene(scene);
        stage.show();
    }

    public void pageCreate() throws IOException {
        try {
            FXMLLoader loader = new FXMLLoader(ManagerApplication.class.getResource("CreateTask.fxml"));
            Parent parent = loader.load();
            CreateTaskController createController = loader.getController();
            createController.setApplication(this);
            rootContainer.getChildren().setAll(parent);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void firstPage() {
        if(fxmlLoader==null || firstPage == null){
            try {
                fxmlLoader = new FXMLLoader(ManagerApplication.class.getResource("calendarView.fxml"));
                firstPage = fxmlLoader.load();
                controller = fxmlLoader.getController();
                controller.setApplication(this);
                controller.setTaskViewController(taskViewController);
                rootContainer.getChildren().setAll(firstPage);

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } else {
            rootContainer.getChildren().setAll(firstPage);
        }
    }

    public void taskView(String name, String type, LocalDate dateOfTask, String time, String comment, String completed, int id, CheckBox box){
            try {
                FXMLLoader viewLoader = new FXMLLoader(ManagerApplication.class.getResource("taskView.fxml"));
                Parent taskView = viewLoader.load();
                taskViewController = viewLoader.getController();
                taskViewController.setApplication(this);
                taskViewController.setCheckBox(box);
                taskViewController.fiilThePage(name, type, dateOfTask, time, comment, completed, id);
                rootContainer.getChildren().setAll(taskView);

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
    }

    public void editView(LocalDate oldDate, int id, CheckBox box){
        try {
            FXMLLoader editLoader = new FXMLLoader(ManagerApplication.class.getResource("taskEdit.fxml"));
            Parent editView = editLoader.load();
            editController = editLoader.getController();
            editController.setApplication(this);
            editController.setId(id);
            editController.setCheckBox(box);
            editController.setOldDate(oldDate);
            rootContainer.getChildren().setAll(editView);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}