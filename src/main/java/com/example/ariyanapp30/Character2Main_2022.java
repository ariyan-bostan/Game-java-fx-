package com.example.ariyanapp30;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.FileWriter;
import java.io.IOException;

public class Character2Main_2022 implements Character2Main {
    private  ImageView view1 = new ImageView("E:\\Program Files (x86)\\CODING\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\Character Main\\person2.png");
    private CharacterMain characterMain;
    private BarrierGame barrierGame;
    private CanGetViewEnemy1 viewEnemy1;
    private CanGetViewEnemy2 viewEnemy2;
    private CanGetViewEnemy3 viewEnemy3;
    private CanGetViewShot viewShot;
    private CanGetViewShot1 viewShot1;
    private CanGetViewShot2 viewShot2;
    private Pane pane;


    private int jons = 10;


    public Character2Main_2022(Pane pane, CharacterMain characterMain, BarrierGame barrierGame,
                               CanGetViewEnemy1 viewEnemy1,CanGetViewEnemy2 viewEnemy2,
                               CanGetViewEnemy3 viewEnemy3,CanGetViewShot viewShot,
                               CanGetViewShot1 viewShot1,CanGetViewShot2 viewShot2) {
        this.barrierGame=barrierGame;
        this.viewEnemy1=viewEnemy1;
        this.viewEnemy2=viewEnemy2;
        this.viewEnemy3=viewEnemy3;
        this.viewShot=viewShot;
        this.viewShot1=viewShot1;
        this.viewShot2=viewShot2;
        this.pane=pane;
        this.characterMain = characterMain;
    }


    public  Timeline moveShootCharacter(HelloController3 helloController3, ImageView view2) {
        Timeline timeline4 = new Timeline();
        KeyFrame keyFrame3 = new KeyFrame(Duration.millis(1), actionEvent -> {
            helloController3.shoots--;
            if (helloController3.shoots<0){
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
                timeline4.stop();
                stage.show();
                Stage stage1 = (Stage)pane.getScene().getWindow();
                stage1.close();
            }
            helloController3.tir.setText(helloController3.shoots+"");
            timeline4.stop();
        });
        timeline4.getKeyFrames().add(keyFrame3);
        timeline4.setCycleCount(Timeline.INDEFINITE);
        timeline4.play();
        Timeline timeline2 = new Timeline();
        KeyFrame keyFrame2 = new KeyFrame(Duration.millis(1), actionEvent -> {
            view2.setX(view2.getX() + 1);
        });
        timeline2.getKeyFrames().add(keyFrame2);
        timeline2.setCycleCount(Timeline.INDEFINITE);
        timeline2.play();
        return timeline2;
    }

    public  ImageView createShootCharacterMain() {
        ImageView view2 = new ImageView("E:\\Program Files (x86)\\CODING\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\Tool Character\\imgbin_explosion-sprite-pixel-art-png.png");
        view2.setX(700);
        view2.setY(730);
        view2.setFitWidth(100);
        view2.setFitHeight(30);
        view2.setRotationAxis(Rotate.Y_AXIS);
        view2.setRotate(0);
        pane.getChildren().add(view2);
        return view2;
    }

    public  void createCharacterMain() {
        pane.getChildren().remove(characterMain.getView());
        view1.setX(700);
        view1.setY(689);
        view1.setFitHeight(100);
        view1.setFitWidth(100);
        view1.setRotationAxis(Rotate.Y_AXIS);
        view1.setRotate(0);
        try {
            pane.getChildren().add(view1);
        } catch (IllegalArgumentException e) {
        }
    }

    public  void checkInterscetsShotsAndRock1( ImageView view2, Timeline timeline2) {
        Timeline timelineInterscetsShotsAndRock = new Timeline();
        KeyFrame keyFrameInterscetsShotsAndRock = new KeyFrame(Duration.millis(1), actionEvent -> {
            pane.requestFocus();
            if (view2.intersects(barrierGame.getRock1().getBoundsInParent())) {
                timeline2.stop();
                pane.getChildren().remove(view2);
            }
        });
        timelineInterscetsShotsAndRock.getKeyFrames().add(keyFrameInterscetsShotsAndRock);
        timelineInterscetsShotsAndRock.setCycleCount(Timeline.INDEFINITE);
        timelineInterscetsShotsAndRock.play();
    }

    public  void checkInterscetsShotsAndRock2(  ImageView view2, Timeline timeline2) {
        Timeline timelineInterscetsShotsAndRock1 = new Timeline();
        KeyFrame keyFrameInterscetsShotsAndRock1 = new KeyFrame(Duration.millis(1), actionEvent -> {
            pane.requestFocus();
            if (view2.intersects(barrierGame.getRock2().getBoundsInParent())) {
                timeline2.stop();
                pane.getChildren().remove(view2);
            }
        });
        timelineInterscetsShotsAndRock1.getKeyFrames().add(keyFrameInterscetsShotsAndRock1);
        timelineInterscetsShotsAndRock1.setCycleCount(Timeline.INDEFINITE);
        timelineInterscetsShotsAndRock1.play();
    }

    public  void checkInterscetsShotsAndRock3(ImageView view2, Timeline timeline2) {
        Timeline timelineInterscetsShotsAndRock2 = new Timeline();
        KeyFrame keyFrameInterscetsShotsAndRock2 = new KeyFrame(Duration.millis(1), actionEvent -> {
            pane.requestFocus();
            if (view2.intersects(barrierGame.getRock3().getBoundsInParent())) {
                timeline2.stop();
                pane.getChildren().remove(view2);
            }
        });
        timelineInterscetsShotsAndRock2.getKeyFrames().add(keyFrameInterscetsShotsAndRock2);
        timelineInterscetsShotsAndRock2.setCycleCount(Timeline.INDEFINITE);
        timelineInterscetsShotsAndRock2.play();
    }

    public  void growUpCharacterMain2Left(FoodCharacter foodCharacter) {
        Timeline timeline3 = new Timeline();
        KeyFrame keyFrame3 = new KeyFrame(Duration.millis(1), actionEvent -> {
            if (foodCharacter.getViewFood().intersects(characterMain.getView().getBoundsInParent())) {
                view1.setY(view1.getY() - .3);
                view1.setFitWidth(characterMain.getView().getFitWidth());
                view1.setFitHeight(characterMain.getView().getFitHeight());
                timeline3.stop();
            }
        });
        timeline3.getKeyFrames().add(keyFrame3);
        timeline3.setCycleCount(Timeline.INDEFINITE);
        timeline3.play();
    }

    public  void growUpCharcterMain2Right(FoodCharacter foodCharacter) {
        Timeline timeline3 = new Timeline();
        KeyFrame keyFrame3 = new KeyFrame(Duration.millis(1), actionEvent -> {
            if (foodCharacter.getViewFood().intersects(characterMain.getView().getBoundsInParent())) {
                view1.setY(view1.getY() - .3);
                view1.setFitWidth(characterMain.getView().getFitWidth());
                view1.setFitHeight(characterMain.getView().getFitHeight());
                timeline3.stop();
            }
        });
        timeline3.getKeyFrames().add(keyFrame3);
        timeline3.setCycleCount(Timeline.INDEFINITE);
        timeline3.play();
    }

    public  void checkInterscetsShotsAndFixedEnemy1(Timeline timelineViweShot, ImageView view2, Timeline timeline2, Timeline timelineInterscetsShotPersonAndFixedEnemy3, Timeline timelineInterscetsShotPersonAndFixedEnemy2,Timeline timeline) {
        Timeline timelineInterscetsShotPersonAndFixedEnemy = new Timeline();
        KeyFrame keyFrameInterscetsShotPersonAndFixedEnemy = new KeyFrame(Duration.millis(1), actionEvent -> {
            if (view2.intersects(viewEnemy1.getViewEnemy1().getBoundsInParent())) {
                timelineInterscetsShotPersonAndFixedEnemy2.stop();
                timelineInterscetsShotPersonAndFixedEnemy3.stop();
                timeline2.stop();
                timeline.stop();
//                enemy2.shotFixedEnemy1().stop();
                timelineViweShot.stop();
                timelineInterscetsShotPersonAndFixedEnemy.stop();
                pane.getChildren().remove(viewEnemy1.getViewEnemy1());
                pane.getChildren().remove(viewShot.getViewShot());
                pane.getChildren().remove(view2);
            }
        });
        timelineInterscetsShotPersonAndFixedEnemy.getKeyFrames().add(keyFrameInterscetsShotPersonAndFixedEnemy);
        timelineInterscetsShotPersonAndFixedEnemy.setCycleCount(Timeline.INDEFINITE);
        timelineInterscetsShotPersonAndFixedEnemy.play();
    }

    public  Timeline checkInterscetsShotsAndFixedEnemy2(Timeline timelineViweShot1, ImageView view2, Timeline timeline2, Timeline timelineInterscetsShotPersonAndFixedEnemy3,Timeline timeline) {
        Timeline timelineInterscetsShotPersonAndFixedEnemy1 = new Timeline();
        KeyFrame keyFrameInterscetsShotPersonAndFixedEnemy1 = new KeyFrame(Duration.millis(1), actionEvent -> {
            if (view2.intersects(viewEnemy2.getViewEnemy2().getBoundsInLocal())) {
                timelineInterscetsShotPersonAndFixedEnemy3.stop();
                timeline2.stop();
                timeline.stop();
                //enemy2.shotFixedEnemy2().stop();
                timelineViweShot1.stop();
                timelineInterscetsShotPersonAndFixedEnemy1.stop();
                pane.getChildren().remove(viewEnemy2.getViewEnemy2());
                pane.getChildren().remove(viewShot1.getViewShot1());
                pane.getChildren().remove(view2);
            }
        });
        timelineInterscetsShotPersonAndFixedEnemy1.getKeyFrames().add(keyFrameInterscetsShotPersonAndFixedEnemy1);
        timelineInterscetsShotPersonAndFixedEnemy1.setCycleCount(Timeline.INDEFINITE);
        timelineInterscetsShotPersonAndFixedEnemy1.play();
        return timelineInterscetsShotPersonAndFixedEnemy1;
    }

    public Timeline checkInterscetsShotPersonAndFixedEnemy3(Timeline timelineViweShot2, ImageView view2, Timeline timeline2,Timeline timeline) {
        Timeline timelineInterscetsShotPersonAndFixedEnemy2 = new Timeline();
        KeyFrame keyFrameInterscetsShotPersonAndFixedEnemy2 = new KeyFrame(Duration.millis(1), actionEvent -> {
            if (view2.intersects(viewEnemy3.getViewEnemy3().getBoundsInLocal())) {
                timeline2.stop();
                timeline.stop();
                timelineViweShot2.stop();
                timelineInterscetsShotPersonAndFixedEnemy2.stop();
                pane.getChildren().remove(viewEnemy3.getViewEnemy3());
                pane.getChildren().remove(viewShot2.getViewShot2());
                pane.getChildren().remove(view2);
            }
        });
        timelineInterscetsShotPersonAndFixedEnemy2.getKeyFrames().add(keyFrameInterscetsShotPersonAndFixedEnemy2);
        timelineInterscetsShotPersonAndFixedEnemy2.setCycleCount(Timeline.INDEFINITE);
        timelineInterscetsShotPersonAndFixedEnemy2.play();
        return timelineInterscetsShotPersonAndFixedEnemy2;
    }

    public void createCharacterMainLeft(HelloController3 helloController3) {
        helloController3.pane.getChildren().remove(characterMain.getView());
        view1.setX(700);
        view1.setY(689);
        view1.setFitHeight(100);
        view1.setFitWidth(100);
        view1.setRotationAxis(Rotate.Y_AXIS);
        view1.setRotate(180);
        try {
            helloController3.pane.getChildren().add(view1);
        } catch (IllegalArgumentException e) {
        }
    }

    public Timeline moveShootCharacterLeft(HelloController3 helloController3,ImageView view2) {
        Timeline timeline4 = new Timeline();
        KeyFrame keyFrame3 = new KeyFrame(Duration.millis(1), actionEvent -> {
            helloController3.shoots--;
            if (helloController3.shoots<0){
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
                timeline4.stop();
                stage.show();
                Stage stage1 = (Stage) helloController3.pane.getScene().getWindow();
                stage1.close();
            }
            helloController3.tir.setText(helloController3.shoots+"");
            timeline4.stop();
        });
        timeline4.getKeyFrames().add(keyFrame3);
        timeline4.setCycleCount(Timeline.INDEFINITE);
        timeline4.play();
        Timeline timeline2 = new Timeline();
        KeyFrame keyFrame2 = new KeyFrame(Duration.millis(1), actionEvent -> {
            view2.setX(view2.getX() - 1);
        });
        timeline2.getKeyFrames().add(keyFrame2);
        timeline2.setCycleCount(Timeline.INDEFINITE);
        timeline2.play();
        return timeline2;
    }

    public ImageView createShootCharacterLeft(HelloController3 helloController3) {
        ImageView view2 = new ImageView("C:\\Users\\CheetahIT\\Downloads\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\Tool Character\\imgbin_explosion-sprite-pixel-art-png.png");
        view2.setX(700);
        view2.setY(750);
        view2.setFitWidth(100);
        view2.setFitHeight(30);
        view2.setRotationAxis(Rotate.Y_AXIS);
        view2.setRotate(180);
        helloController3.pane.getChildren().add(view2);
        return view2;
    }
    @Override
    public  ImageView getView1() {
        return view1;
    }
}
