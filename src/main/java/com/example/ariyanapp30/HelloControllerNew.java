package com.example.ariyanapp30;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class HelloControllerNew {
    @FXML
    Pane pane;
    @FXML
    TextField name, familyName, user;
    @FXML
    PasswordField pass;
    @FXML
    Button buttonSave, ButtonBack;
    private ArrayList listName = new ArrayList<String>();
    private ArrayList listFamily = new ArrayList<String>();

    private ArrayList listUserNew = new ArrayList<String>();

    private ArrayList listPass = new ArrayList<String>();
    private int count = 0;
    private int shomaresh = 0;

    public void initialize() {
        pane.getStylesheets().add("CssNew.css");
        ImageView view = new ImageView("E:\\Program Files (x86)\\CODING\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\BackGround\\tumblr_n3ye6c5MF41r4iqlro1_400.gif");
        view.setX(200);
        view.setY(250);
        view.setFitWidth(200);
        view.setFitHeight(200);
        pane.getChildren().add(view);
        buttonSave.setOnAction(actionEvent -> {
            if (name.getText().equals("")) {
                replace("name");
                addStylesheets("CssNewName.css");
            } else
                removeStylesheets("CssNewName.css");
            if (familyName.getText().equals("")) {
                replace("Family");
                addStylesheets("CssNewFamily.css");
            } else
                removeStylesheets("CssNewFamily.css");
            if (user.getText().equals("")) {
                replace("user");
                addStylesheets("CssNewUser.css");
            } else
                removeStylesheets("CssNewUser.css");
            if (pass.getText().equals("")) {
                replace("password");
                addStylesheets("CssNewPass.css");
            } else
                removeStylesheets("CssNewPass.css");
        });

        button();
    }


    private void replace(String i) {
        var alert = new Alert(Alert.AlertType.ERROR);
        alert.setContentText("Filed " + i + "is null");
        alert.show();

    }

    private void addStylesheets(String i) {
        pane.getStylesheets().add(i);
    }

    private void removeStylesheets(String i) {
        pane.getStylesheets().remove(i);
    }

    private void button() {
        ButtonBack.setOnAction(actionEvent -> {
            if (!name.getText().equals("") && !familyName.getText().equals("") && !user.getText().equals("") && !pass.getText().equals("")) {
                try (var fileWriterName = new FileWriter("ListName.txt", true);
                     var fileWriterFamily = new FileWriter("ListFamilyName.txt", true);
                     var fileWriterUsers = new FileWriter("ListUsers.txt", true);
                     var fileWriterPass = new FileWriter("ListPassword.txt", true)) {
                    fileWriterUsers.write(user.getText() + "\n");
                    fileWriterName.write(name.getText() + "\n");
                    fileWriterFamily.write(familyName.getText() + "\n");
                    fileWriterPass.write(pass.getText() + "\n");
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                }
                Scanner scanner = null;
                try {
                    scanner = new Scanner(new File("ListUsers.txt"));
                } catch (FileNotFoundException e) {
                    System.out.println(e.getMessage());
                }

                while (scanner.hasNextLine()) {
                    listUserNew.add(scanner.nextLine());
                }
                saveArrays("ListName.txt", listName);
                saveArrays("ListFamilyName.txt", listFamily);
                saveArrays("ListPassword.txt", listPass);
                for (int i = 0; i < listUserNew.size() - 1; i++) {
                    for (int j = i + 1; j < listUserNew.size() - 1; j++) {
                        if (listUserNew.get(i).equals(listUserNew.get(j))) {
                            listUserNew.remove(j);
                            listName.remove(j);
                            listFamily.remove(j);
                            listPass.remove(j);
                        }
                    }
                }

                for (int i = 0; i < listUserNew.size() - 1; i++) {
                    if (!listUserNew.get(i).equals(user.getText())) {
                        count++;
                    }
                    if (listUserNew.get(i).equals(user.getText())) {
                        count--;
                        listUserNew.remove(listUserNew.size() - 1);
                    }
                }
                System.out.println("shomaresh:" + count);
                System.out.println("list:" + listUserNew);
                System.out.println("sizze:" + listUserNew.size());
                try (FileWriter finalyFileUser = new FileWriter("finalyFileUser.txt", true);
                     FileWriter finalyFilePass=new FileWriter("finalyFilePass.txt",true);){
                    for (int i=0;i<listUserNew.size();i++){
                        finalyFileUser.write(listUserNew.get(i)+"\n");
                        finalyFilePass.write(listPass.get(i)+"\n");
                    }
                }catch (IOException e){
                    System.out.println(e.getMessage());
                }
                if (listUserNew.size() - count == 1) {
                    System.out.println(listName);
                    System.out.println(listFamily);
                    System.out.println(listUserNew);
                    System.out.println(listPass);
                    Stage stage = new Stage();
                    FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
                    Scene scene = null;
                    try {
                        scene = new Scene(fxmlLoader.load(), 500, 500);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    stage.setScene(scene);
                    stage.show();
                    Stage stage1 = (Stage) pane.getScene().getWindow();
                    stage1.close();
                } else {
                    var alert = new Alert(Alert.AlertType.ERROR);
                    alert.setContentText("your username before you,on person use it plaese close window and change it ");
                    alert.show();
                }
            }
        });
    }

    private void saveArrays(String i, ArrayList<String> save) {
        Scanner scanner = null;
        try {
            scanner = new Scanner(new File(i));
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }
        while (scanner.hasNextLine()) {
            save.add(scanner.nextLine());
        }
    }

    private void saveArraysUsers(String i, ArrayList<String> save) {
        Scanner scanner = null;
        try {
            scanner = new Scanner(new File(i));
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }
        while (scanner.hasNextLine()) {
            save.add(scanner.nextLine());
        }
    }
}
