package com.example.ariyanapp30;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.FileWriter;
import java.io.IOException;

public class Enemy2_2022 implements Enemy2 {

    private ImageView viewShot1 = new ImageView("E:\\Program Files (x86)\\CODING\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\Tool Character\\imgbin_explosion-sprite-pixel-art-png.png");
    private ImageView viewShot2 = new ImageView("E:\\Program Files (x86)\\CODING\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\Tool Character\\imgbin_explosion-sprite-pixel-art-png.png");
    private ImageView viewShot = new ImageView("E:\\Program Files (x86)\\CODING\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\Tool Character\\imgbin_explosion-sprite-pixel-art-png.png");
    private CharacterMain character;
    private Pane pane;
    private ImageView viewEnemy1 = new ImageView("E:\\Program Files (x86)\\CODING\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\Enemy\\pngwing.com(1).png");
    private ImageView viewEnemy2 = new ImageView("E:\\Program Files (x86)\\CODING\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\Enemy\\pngwing.com(1).png");
    private ImageView viewEnemy3 = new ImageView("E:\\Program Files (x86)\\CODING\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\Enemy\\pngwing.com(1).png");
    public Enemy2_2022(Pane pane, CharacterMain character) {
        this.pane = pane;
        this.character = character;
    }

    public void fixedEnemy1() {
        viewEnemy1.setX(2500);
        viewEnemy1.setY(660);
        viewEnemy1.setFitHeight(125);
        viewEnemy1.setFitWidth(125);
        pane.getChildren().add(viewEnemy1);
    }

    public Timeline shotFixedEnemy1() {
        Timeline timelineShot = new Timeline();
        KeyFrame keyFrameShot = new KeyFrame(Duration.millis(3000), actionEvent -> {
            viewShot.setX(viewEnemy1.getX());
            viewShot.setY(730);
            viewShot.setFitWidth(50);
            viewShot.setFitHeight(50);
            try {
                pane.getChildren().add(viewShot);
            } catch (IllegalArgumentException e) {
            }
            Timeline timelineShot1 = new Timeline();
            KeyFrame keyFrameShot1 = new KeyFrame(Duration.millis(100), actionEvent13 -> {
                if (character.getView().getX() < viewEnemy1.getX())
                    viewShot.setX(viewShot.getX() - 1);
                if (character.getView().getX() > viewEnemy1.getX())
                    viewShot.setX(viewShot.getX() + 1);
            });
            timelineShot1.getKeyFrames().add(keyFrameShot1);
            timelineShot1.setCycleCount(Timeline.INDEFINITE);
            timelineShot1.play();
        });
        timelineShot.getKeyFrames().add(keyFrameShot);
        timelineShot.setCycleCount(Timeline.INDEFINITE);
        timelineShot.play();
        return timelineShot;
    }

    public void fixedEnemy2() {
        viewEnemy2.setX(4500);
        viewEnemy2.setY(660);
        viewEnemy2.setFitHeight(125);
        viewEnemy2.setFitWidth(125);
        pane.getChildren().add(viewEnemy2);
    }

    public Timeline shotFixedEnemy2() {
        Timeline timelineShot1 = new Timeline();
        KeyFrame keyFrameShot1 = new KeyFrame(Duration.millis(3000), actionEvent -> {
            viewShot1.setX(viewEnemy2.getX());
            viewShot1.setY(730);
            viewShot1.setFitWidth(50);
            viewShot1.setFitHeight(50);
            try {
                pane.getChildren().add(viewShot1);
            } catch (IllegalArgumentException e) {
            }
            Timeline timelineShot2 = new Timeline();
            KeyFrame keyFrameShot2 = new KeyFrame(Duration.millis(100), actionEvent13 -> {
                if (character.getView().getX() < viewEnemy2.getX())
                    viewShot1.setX(viewShot1.getX() - .5);
                if (character.getView().getX() > viewEnemy2.getX())
                    viewShot1.setX(viewShot1.getX() + .5);
            });
            timelineShot2.getKeyFrames().add(keyFrameShot2);
            timelineShot2.setCycleCount(Timeline.INDEFINITE);
            timelineShot2.play();
        });
        timelineShot1.getKeyFrames().add(keyFrameShot1);
        timelineShot1.setCycleCount(Timeline.INDEFINITE);
        timelineShot1.play();
        return timelineShot1 ;
    }

    public void fixedEnemy3() {
        viewEnemy3.setX(6500);
        viewEnemy3.setY(660);
        viewEnemy3.setFitHeight(125);
        viewEnemy3.setFitWidth(125);
        pane.getChildren().add(viewEnemy3);
    }


    public Timeline shotFixedEnemy3() {
        Timeline timelineShot2 = new Timeline();
        KeyFrame keyFrameShot2 = new KeyFrame(Duration.millis(3000), actionEvent -> {
            viewShot2.setX(viewEnemy3.getX());
            viewShot2.setY(730);
            viewShot2.setFitWidth(50);
            viewShot2.setFitHeight(50);
            try {
                pane.getChildren().add(viewShot2);
            } catch (IllegalArgumentException e) {
            }
            Timeline timelineShot3 = new Timeline();
            KeyFrame keyFrameShot3 = new KeyFrame(Duration.millis(100), actionEvent13 -> {
                if (character.getView().getX() < viewEnemy3.getX())
                    viewShot2.setX(viewShot2.getX() - .25);
                if (character.getView().getX() > viewEnemy3.getX())
                    viewShot2.setX(viewShot2.getX() + .25);
            });
            timelineShot3.getKeyFrames().add(keyFrameShot3);
            timelineShot3.setCycleCount(Timeline.INDEFINITE);
            timelineShot3.play();
        });
        timelineShot2.getKeyFrames().add(keyFrameShot2);
        timelineShot2.setCycleCount(Timeline.INDEFINITE);
        timelineShot2.play();
        return timelineShot2;
    }

    public Timeline checkIntersectShotFixedEmey3(HelloController3 helloController3) {
        Timeline timelineViweShot2 = new Timeline();
        KeyFrame keyFrameViweShot2 = new KeyFrame(Duration.millis(1), actionEvent -> {
            pane.requestFocus();
            if (viewShot2.intersects(character.getView().getBoundsInLocal())) {
                pane.getChildren().remove(character.getView());
                timelineViweShot2.stop();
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
                timelineViweShot2.stop();
                stage.show();
                Stage stage1 = (Stage)pane.getScene().getWindow();
                stage1.close();
            }
        });
        timelineViweShot2.getKeyFrames().add(keyFrameViweShot2);
        timelineViweShot2.setCycleCount(Timeline.INDEFINITE);
        timelineViweShot2.play();
        return timelineViweShot2;
    }

    public Timeline checkIntersectShotFixedEmey2(HelloController3 helloController3) {
        Timeline timelineViweShot1 = new Timeline();
        KeyFrame keyFrameViweShot1 = new KeyFrame(Duration.millis(1), actionEvent -> {
            pane.requestFocus();
            if (viewShot1.intersects(character.getView().getBoundsInLocal())) {
                pane.getChildren().remove(character.getView());
                timelineViweShot1.stop();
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
                timelineViweShot1.stop();
                stage.show();
                Stage stage1 = (Stage)pane.getScene().getWindow();
                stage1.close();
            }
        });
        timelineViweShot1.getKeyFrames().add(keyFrameViweShot1);
        timelineViweShot1.setCycleCount(Timeline.INDEFINITE);
        timelineViweShot1.play();
        return timelineViweShot1;
    }

    public Timeline checkIntersectShotFixedEmey1(HelloController3 helloController3) {
        Timeline timelineViweShot = new Timeline();
        KeyFrame keyFrameViweShot = new KeyFrame(Duration.millis(1), actionEvent -> {
            pane.requestFocus();
            if (viewShot.intersects(character.getView().getBoundsInLocal())) {
                pane.getChildren().remove(character.getView());
                timelineViweShot.stop();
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
                timelineViweShot.stop();
                stage.show();
                Stage stage1 = (Stage) pane.getScene().getWindow();
                stage1.close();
            }
        });
        timelineViweShot.getKeyFrames().add(keyFrameViweShot);
        timelineViweShot.setCycleCount(Timeline.INDEFINITE);
        timelineViweShot.play();
        return timelineViweShot;
    }

    public void moveShotFixedEnemy() {
        viewShot.setX(viewShot.getX() + 5.5);
        viewShot1.setX(viewShot1.getX() + 5.5);
        viewShot2.setX(viewShot2.getX() + 5.5);
    }

    public void moveFixedEnemys() {
        viewEnemy1.setX(viewEnemy1.getX() + 5.5);
        viewEnemy2.setX(viewEnemy2.getX() + 5.5);
        viewEnemy3.setX(viewEnemy3.getX() + 5.5);
    }

    public void moveShotFixedEnemyRight(HelloController3 helloController3) {
        viewShot.setX(viewShot.getX() - 5.5);
        viewShot1.setX(viewShot1.getX() - 5.5);
        viewShot2.setX(viewShot2.getX() - 5.5);
    }

    public void moveFixedEnemysRight() {
        viewEnemy1.setX(viewEnemy1.getX() - 5.5);
        viewEnemy2.setX(viewEnemy2.getX() - 5.5);
        viewEnemy3.setX(viewEnemy3.getX() - 5.5);
    }

    public void checkInterscetsShotsAndFixedEnemy1Left(HelloController3 helloController3, Timeline timelineViweShot, ImageView view2, Timeline timeline2, Timeline timelineInterscetsShotPersonAndFixedEnemy2, Timeline timelineInterscetsShotPersonAndFixedEnemy1,Timeline timeline) {
        Timeline timelineInterscetsShotPersonAndFixedEnemy = new Timeline();
        KeyFrame keyFrameInterscetsShotPersonAndFixedEnemy = new KeyFrame(Duration.millis(1), actionEvent -> {
            if (view2.intersects(viewEnemy1.getBoundsInParent())) {
                timelineInterscetsShotPersonAndFixedEnemy1.stop();
                timelineInterscetsShotPersonAndFixedEnemy2.stop();
                timeline2.stop();
                timeline.stop();
                //shotFixedEnemy1().stop();
                timelineViweShot.stop();
                timelineInterscetsShotPersonAndFixedEnemy.stop();
                helloController3.pane.getChildren().remove(viewEnemy1);
                helloController3.pane.getChildren().remove(viewShot);
                helloController3.pane.getChildren().remove(view2);
            }
        });
        timelineInterscetsShotPersonAndFixedEnemy.getKeyFrames().add(keyFrameInterscetsShotPersonAndFixedEnemy);
        timelineInterscetsShotPersonAndFixedEnemy.setCycleCount(Timeline.INDEFINITE);
        timelineInterscetsShotPersonAndFixedEnemy.play();
    }

    public Timeline checkInterscetsShotPersonAndFixedEnemy2(HelloController3 helloController3,Timeline timelineViweShot1, ImageView view2, Timeline timeline2, Timeline timelineInterscetsShotPersonAndFixedEnemy2,Timeline timeline) {
        Timeline timelineInterscetsShotPersonAndFixedEnemy1 = new Timeline();
        KeyFrame keyFrameInterscetsShotPersonAndFixedEnemy1 = new KeyFrame(Duration.millis(1), actionEvent -> {
            if (view2.intersects(viewEnemy2.getBoundsInLocal())) {
                timelineInterscetsShotPersonAndFixedEnemy2.stop();
                timeline2.stop();
                timeline.stop();
               // shotFixedEnemy2().stop();
                timelineViweShot1.stop();
                timelineInterscetsShotPersonAndFixedEnemy1.stop();
                helloController3.pane.getChildren().remove(viewEnemy2);
                helloController3.pane.getChildren().remove(viewShot1);
                helloController3.pane.getChildren().remove(view2);
            }
        });
        timelineInterscetsShotPersonAndFixedEnemy1.getKeyFrames().add(keyFrameInterscetsShotPersonAndFixedEnemy1);
        timelineInterscetsShotPersonAndFixedEnemy1.setCycleCount(Timeline.INDEFINITE);
        timelineInterscetsShotPersonAndFixedEnemy1.play();
        return timelineInterscetsShotPersonAndFixedEnemy1;
    }

    public Timeline checkInterscetsShotPersonAndFixedEnemy3Left(HelloController3 helloController3,Timeline timelineViweShot2, ImageView view2, Timeline timeline2,Timeline timeline) {
        Timeline timelineInterscetsShotPersonAndFixedEnemy2 = new Timeline();
        KeyFrame keyFrameInterscetsShotPersonAndFixedEnemy2 = new KeyFrame(Duration.millis(1), actionEvent -> {
            if (view2.intersects(viewEnemy3.getBoundsInLocal())) {
                timeline2.stop();
                timeline.stop();
//                shotFixedEnemy3().stop();
                timelineViweShot2.stop();
                timelineInterscetsShotPersonAndFixedEnemy2.stop();
                helloController3.pane.getChildren().remove(viewEnemy3);
                helloController3.pane.getChildren().remove(viewShot2);
                helloController3.pane.getChildren().remove(view2);
            }
        });
        timelineInterscetsShotPersonAndFixedEnemy2.getKeyFrames().add(keyFrameInterscetsShotPersonAndFixedEnemy2);
        timelineInterscetsShotPersonAndFixedEnemy2.setCycleCount(Timeline.INDEFINITE);
        timelineInterscetsShotPersonAndFixedEnemy2.play();
        return timelineInterscetsShotPersonAndFixedEnemy2;
    }

    @Override
    public ImageView getViewEnemy1() {
        return viewEnemy1;
    }

    @Override
    public ImageView getViewEnemy2() {
        return viewEnemy2;
    }

    @Override
    public ImageView getViewEnemy3() {
        return viewEnemy3;
    }
    @Override
    public ImageView getViewShot() {
        return viewShot;
    }
    @Override
    public ImageView getViewShot1() {
        return viewShot1;
    }

    @Override
    public ImageView getViewShot2() {
        return viewShot2;
    }
}
