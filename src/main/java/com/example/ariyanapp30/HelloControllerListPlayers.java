package com.example.ariyanapp30;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Line;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class HelloControllerListPlayers {
    @FXML
    Pane pane;
    @FXML
    ListView text;
    @FXML
    Button buttonBack;
    public void initialize(){
        pane.getStylesheets().add("CssListPlayer.css");
        ObservableList<String >list= FXCollections.observableArrayList();
        Scanner scanner=null;
        try {
            scanner=new Scanner(new File("FileSavabeghBaziPlayer.txt"));
        }catch (FileNotFoundException e){
            System.out.println(e.getMessage());
        }
        while (scanner.hasNextLine()){
            list.add(scanner.nextLine());
        }
        text.setItems(list);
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
