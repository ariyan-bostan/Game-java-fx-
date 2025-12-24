package com.example.ariyanapp30;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;

public class HelloController1 {
    @FXML
    Pane pane;
    @FXML
    Button buttonPlayGame,buttonInformation, buttonListPlayers,statistics;
    public void initialize(){
        pane.getStylesheets().add("Css1.css");
        ImageView view=new ImageView("E:\\Program Files (x86)\\CODING\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\BackGround\\1098889_roanimations_kid-goku-gif.gif");
        view.setX(160);
        view.setY(300);
        view.setFitHeight(200);
        view.setFitWidth(200);
        pane.getChildren().add(view);
        Timeline timeline=new Timeline();
        KeyFrame keyFrame=new KeyFrame(Duration.millis(1), actionEvent -> {
            buttonInformation.setTextFill(Color.color(Math.random(),Math.random(),Math.random()));
            buttonPlayGame.setTextFill(Color.color(Math.random(),Math.random(),Math.random()));
            buttonListPlayers.setTextFill(Color.color(Math.random(),Math.random(),Math.random()));
            statistics.setTextFill(Color.color(Math.random(),Math.random(),Math.random()));

        });
        timeline.getKeyFrames().add(keyFrame);
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
        buttonInformation.setOnAction(actionEvent -> {
            Stage stage=new Stage();
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("FXML2.fxml"));
            fxmlLoader.setController(new HelloController2());
            Scene scene=null;
            try {
                scene = new Scene(fxmlLoader.load(), 580, 500);
            }catch (IOException e){
                e.printStackTrace();
            }
            stage.setTitle("Hello!");
            stage.setScene(scene);
            stage.show();
            Stage stage1=(Stage) pane.getScene().getWindow();
            stage1.close();

        });
        buttonPlayGame.setOnAction(actionEvent -> {
            Stage stage=new Stage();
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("FXML3.fxml"));
            fxmlLoader.setController(new HelloController3());
            Scene scene=null;
            try {
                scene = new Scene(fxmlLoader.load(), 1530, 800);
            }catch (IOException e){
                e.printStackTrace();
            }
            stage.setScene(scene);
            stage.show();
            Stage stage1=(Stage) pane.getScene().getWindow();
            stage1.close();
        });
        buttonListPlayers.setOnAction(actionEvent -> {
            Stage stage=new Stage();
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("FXMLSHOWLIST.fxml"));
            fxmlLoader.setController(new HelloControllerListPlayers());
            Scene scene=null;
            try {
                scene = new Scene(fxmlLoader.load(), 580, 500);
            }catch (IOException e){
                e.printStackTrace();
            }
            stage.setTitle("Hello!");
            stage.setScene(scene);
            stage.show();
            Stage stage1=(Stage) pane.getScene().getWindow();
            stage1.close();
        });
        statistics.setOnAction(actionEvent -> {
            Stage stage=new Stage();
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("FXMLSTATISTICS.fxml"));
            fxmlLoader.setController(new Statistics());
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
