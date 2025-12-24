package com.example.ariyanapp30;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;

public class HelloController4 {
    @FXML
    Pane pane;
    @FXML
    Button buttonBack,buttonScore;
    @FXML
    Label massage;
    public void initialize(){
        pane.getStylesheets().add("Css4.css");
        ImageView view=new ImageView("E:\\Program Files (x86)\\CODING\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\BackGround\\28df8a261aad952f2f3f4c04efebeeb0.gif");
        pane.getChildren().add(view);
        Timeline timeline=new Timeline();
        KeyFrame keyFrame=new KeyFrame(Duration.millis(1), actionEvent -> {
           buttonBack.setTextFill((Color.color(Math.random(),Math.random(),Math.random(),Math.random())));
           buttonScore.setTextFill((Color.color(Math.random(),Math.random(),Math.random(),Math.random())));
        });
        timeline.getKeyFrames().add(keyFrame);
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
        buttonBack.setOnMouseClicked(actionEvent -> {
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
        buttonScore.setOnMouseClicked(actionEvent -> {
            Stage stage=new Stage();
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("FXML5.fxml"));
            fxmlLoader.setController(new HelloController5());
            Scene scene=null;
            try {
                scene = new Scene(fxmlLoader.load(), 500, 550);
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
