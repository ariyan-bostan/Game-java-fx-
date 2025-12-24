package com.example.ariyanapp30;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.FileWriter;
import java.io.IOException;

public class Enemy1_2022 implements Enemy1 {
    private CharacterMain character;
    private ImageView imageViewEnemy = new ImageView("E:\\\\Program Files (x86)\\\\CODING\\\\Project Java\\\\ariyanApp30\\\\src\\\\main\\\\resources\\\\com\\\\example\\\\ariyanapp30\\\\Enemy\\\\Flappy-Bird-Pixel-Art-PNG-Download-Image.gif");
    private int jons = 10;

    public Enemy1_2022(CharacterMain character) {
        this.character=character;
    }


    public Timeline createEnemyBird(HelloController3 helloController3) {
        helloController3.jon.setText(jons+"");
        Timeline timelineMove = new Timeline();
        KeyFrame keyFrameMove = new KeyFrame(Duration.millis(8000), actionEvent -> {
            imageViewEnemy.setX(1200);
            imageViewEnemy.setY(705);
            imageViewEnemy.setFitHeight(50);
            imageViewEnemy.setFitWidth(50);
            try {
                helloController3.pane.getChildren().add(imageViewEnemy);

            } catch (IllegalArgumentException e) {
            }
            Timeline timeline = new Timeline();
            KeyFrame keyFrame1 = new KeyFrame(Duration.millis(100), actionEvent12 -> {
                imageViewEnemy.setX(imageViewEnemy.getX() - 1);
            });
            timeline.getKeyFrames().add(keyFrame1);
            timeline.setCycleCount(Timeline.INDEFINITE);
            timeline.play();
            Timeline timelineJon = new Timeline();
            KeyFrame keyFramejon = new KeyFrame(Duration.millis(100), actionEvent12 -> {
                helloController3.pane.requestFocus();
                if (character.getView().intersects(imageViewEnemy.getBoundsInLocal())){
                    jons--;
                    if (jons<0){
                        try (FileWriter fileScore=new FileWriter("finalyFileScore.txt",true);
                             FileWriter fileMin=new FileWriter("finalyFileMin.txt",true);
                             FileWriter fileSec=new FileWriter("finalyFileSec.txt",true);){
                            fileScore.write(helloController3.score.getText()+"\n");
                            fileMin.write(helloController3.min.getText()+"\n");
                            fileSec.write(helloController3.sec.getText()+"\n");
                        }catch (IOException e){
                            System.out.println(e.getMessage());
                        }
                        Stage stage = new Stage();
                        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("FXML4.fxml"));
                        fxmlLoader.setController(new HelloController4());
                        Scene scene = null;
                        try {
                            scene = new Scene(fxmlLoader.load(), 580, 500);
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        stage.setScene(scene);
                        timelineJon.stop();
                        stage.show();
                        Stage stage1 = (Stage) helloController3.pane.getScene().getWindow();
                        stage1.close();
                    }
                    helloController3.jon.setText(jons+"");
                    timelineJon.stop();
                }
            });
            timelineJon.getKeyFrames().add(keyFramejon);
            timelineJon.setCycleCount(Timeline.INDEFINITE);
            timelineJon.play();
        });
        timelineMove.getKeyFrames().add(keyFrameMove);
        timelineMove.setCycleCount(Timeline.INDEFINITE);
        timelineMove.play();

        return timelineMove;
    }

    public void moveBirdEnemyLeft() {
        imageViewEnemy.setX(imageViewEnemy.getX() + 1.5);
    }

    public void moveBirdEnemyRight() {
        imageViewEnemy.setX(imageViewEnemy.getX() - 5.5);
    }

    public void checkIntersectsBirdEnemy(HelloController3 helloController3, ImageView view) {
        Timeline timeline = new Timeline();
        KeyFrame keyFrame = new KeyFrame(Duration.millis(1), actionEvent -> {

            helloController3.pane.requestFocus();
            if (view.intersects(imageViewEnemy.getBoundsInLocal())) {
                helloController3.pane.getChildren().remove(imageViewEnemy);
            }
        });
        timeline.getKeyFrames().add(keyFrame);
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }
    @Override
    public ImageView getImageViewEnemy() {
        return imageViewEnemy;
    }
}
