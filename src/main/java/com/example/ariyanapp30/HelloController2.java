package com.example.ariyanapp30;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloController2 {
    @FXML
    Pane pane;
    @FXML
    Button buttonBack;
    public void initialize(){
        pane.getStylesheets().add("Css3.css");
        buttonBack.setOnAction(actionEvent -> {
        Stage stage=new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("FXML1.fxml"));
        fxmlLoader.setController(new HelloController1());
        Scene scene=null;
        try {
            scene = new Scene(fxmlLoader.load(), 580, 500);
        }catch (IOException e){
            e.printStackTrace();
        }
        stage.setScene(scene);
        stage.show();
        Stage stage1=(Stage) pane.getScene().getWindow();
        stage1.close();
        });
    }
}
