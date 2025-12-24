package com.example.ariyanapp30;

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
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class HelloController {
    @FXML
    Pane pane;
    @FXML
    TextField user;
    @FXML
    PasswordField pasUser;
    @FXML
    Button button, buttonNew;
    private ArrayList<String> finalyListUser = new ArrayList<>();
    private ArrayList<String> finalyListPass = new ArrayList<>();

    public void initialize() {

        pane.getStylesheets().add("Css.css");
        ImageView view = new ImageView("E:\\Program Files (x86)\\CODING\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\BackGround\\forInput.gif");
        view.setX(240);
        view.setY(250);
        view.setFitHeight(200);
        view.setFitWidth(200);
        pane.getChildren().add(view);
        Scanner scanner1 = null;
        Scanner scanner2 = null;
        try {
            scanner1 = new Scanner(new File("finalyFileUser.txt"));
            scanner2 = new Scanner(new File("finalyFilePass.txt"));
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        while (scanner1.hasNextLine()) {
            finalyListUser.add(scanner1.nextLine());
            finalyListPass.add(scanner2.nextLine());
        }
        for (int i = 0; i < finalyListUser.size() - 1; i++) {
            for (int j = i + 1; j < finalyListUser.size() - 1; j++) {
                if (finalyListUser.get(i).equals(finalyListUser.get(j))) {
                    finalyListUser.remove(j);
                    finalyListPass.remove(j);
                }
            }
        }
        System.out.println("finaly list user::>>" + finalyListUser);
        System.out.println("finaly list pass::>>" + finalyListPass);
        button.setOnAction(actionEvent -> {
            if (!user.getText().equals("")) {
                if (!pasUser.getText().equals("")) {
                    for (int i = 0; i < finalyListUser.size(); i++) {
                        if (user.getText().equals(finalyListUser.get(i))&&pasUser.getText().equals(finalyListPass.get(i))) {
                                try (FileWriter fileGetNameUSer = new FileWriter("fileGetNameUSer.txt", true)) {
                                    fileGetNameUSer.write(user.getText() + "\n");
                                } catch (IOException e) {
                                    System.out.println(e.getMessage());
                                }
                                Stage stage = new Stage();
                                FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("FXML1.fxml"));
                                fxmlLoader.setController(new HelloController1());
                                Scene scene = null;
                                try {
                                    scene = new Scene(fxmlLoader.load(), 580, 500);
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                                stage.setScene(scene);
                                stage.show();
                                Stage stage1 = (Stage) pane.getScene().getWindow();
                                stage1.close();
                                break;
                        }
                    }
                } else {
                    var alert = new Alert(Alert.AlertType.ERROR);
                    alert.setContentText("one of filed is null");
                    alert.show();
                }
            } else {
                var alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("one of filed is null");
                alert.show();
            }
        });

        buttonNew.setOnAction(actionEvent -> {
            Stage stage = new Stage();
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("New.fxml"));
            fxmlLoader.setController(new HelloControllerNew());
            Scene scene = null;
            try {
                scene = new Scene(fxmlLoader.load(), 580, 500);
            } catch (IOException e) {
                e.printStackTrace();
            }
            stage.setScene(scene);
            stage.show();
            Stage stage1 = (Stage) pane.getScene().getWindow();
            stage1.close();
        });
    }
}