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
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Statistics {
    @FXML
    Pane pane;
    @FXML
    Button back;
    @FXML
    ListView text;
    private ArrayList<String>list1=new ArrayList<>();
    private ArrayList<String>list2=new ArrayList<>();
    private ArrayList<String>listPlayer=new ArrayList<>();
    public void initialize(){
        pane.getStylesheets().add("CssStatistics.css");
        Scanner scannerGetUser=null;
        Scanner scannerGetIDPlayerInListPlayer=null;
        try {
            scannerGetUser=new Scanner(new File("fileGetNameUSer.txt"));
            scannerGetIDPlayerInListPlayer=new Scanner(new File("FileSavabeghBaziPlayer.txt"));
        }catch (FileNotFoundException e){
            System.out.println(e.getMessage());
        }
        while (scannerGetUser.hasNextLine()){
            list1.add(scannerGetUser.nextLine());
        }
        while (scannerGetIDPlayerInListPlayer.hasNextLine()){
            list2.add(scannerGetIDPlayerInListPlayer.nextLine());
        }
        for (int i=0;i<list2.size();i++){
            if (list1.get(list1.size()-1).equals(list2.get(i).substring(0,list1.get(list1.size()-1).length()))){
                listPlayer.add(list2.get(i));
            }
        }
        ObservableList<String>list= FXCollections.observableArrayList();
        for (int i=0;i<listPlayer.size();i++){
            list.add(listPlayer.get(i));
        }
        text.setItems(list);
        back.setOnAction(actionEvent -> {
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
