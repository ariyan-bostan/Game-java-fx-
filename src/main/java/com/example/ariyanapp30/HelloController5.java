package com.example.ariyanapp30;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class HelloController5 {
    @FXML
    Pane pane;
    @FXML
    Label score,min,sec;
    private ArrayList<String>finlyScore=new ArrayList<>();
    private ArrayList<String>finlyMin=new ArrayList<>();
    private ArrayList<String>finlySec=new ArrayList<>();
    private ArrayList<String>finlyGetUser=new ArrayList<>();
    public void initialize(){
        Scanner scannerGetScore=null;
        Scanner scannerGetMin=null;
        Scanner scannerGetSec=null;
        Scanner scannerGetUSers=null;

        try {
            scannerGetScore=new Scanner(new File("finalyFileScore.txt"));
            scannerGetMin=new Scanner(new File("finalyFileMin.txt"));
            scannerGetSec=new Scanner(new File("finalyFileSec.txt"));
            scannerGetUSers=new Scanner(new File("fileGetNameUser.txt"));
        }catch (FileNotFoundException e){
            System.out.println(e.getMessage());
        }
        while (scannerGetScore.hasNextLine()){
            finlyScore.add(scannerGetScore.nextLine());
            finlyMin.add(scannerGetMin.nextLine());
            finlySec.add(scannerGetSec.nextLine());
        }
        while (scannerGetUSers.hasNextLine()){
            finlyGetUser.add(scannerGetUSers.nextLine());
        }
        System.out.println("name player ::<><>>"+finlyGetUser);
        System.out.println("____________________");
        System.out.println("score::>"+finlyScore);
        System.out.println("min::>"+finlyMin);
        System.out.println("sec::>"+finlySec);
        score.setText(finlyScore.get(finlyScore.size()-1));
        min.setText(finlyMin.get(finlyMin.size()-1));
        sec.setText(finlySec.get(finlySec.size()-1));
        var date=new Date();
        try (FileWriter fileSavabeghBaziPlayer=new FileWriter("FileSavabeghBaziPlayer.txt",true)){
            fileSavabeghBaziPlayer.write(finlyGetUser.get(finlyGetUser.size()-1)+"\t\t\t\t\t"
                    +finlyScore.get(finlyScore.size()-1)+"\t\t\t\t\t"
                    +finlyMin.get(finlyMin.size()-1)+" : "+finlySec.get(finlySec.size()-1)+"\t\t\t\t\t"
                    +date+"\n");
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
        pane.getStylesheets().add("Css5.Css");
        ImageView imageView=new ImageView("E:\\Program Files (x86)\\CODING\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\BackGround\\kindpng_931838.png");
        imageView.setX(0);
        imageView.setY(50);
        imageView.setFitWidth(500);
        imageView.setFitHeight(500);
        pane.getChildren().add(imageView);

    }
}
