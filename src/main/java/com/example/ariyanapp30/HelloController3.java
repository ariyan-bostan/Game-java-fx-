package com.example.ariyanapp30;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.FileWriter;
import java.io.IOException;

public class HelloController3 {
    @FXML
    Pane pane;
    @FXML
    Button buttonRestart, buttonClose;
    @FXML
    Label min, sec, jon, score, tir;
    public int scores = 0;
    public int shoots = 10;
    private int mins, secs;

    public void initialize() {
        tir.setText(10 + "");
        score.setText(scores + "");
        pane.getStylesheets().add("CssGameMian.css");
        colorButtons();
        buttonRestart.setOnAction(actionEvent -> {
            createStage();
        });
        buttonClose();
        timerGame();
        backGroundTir();
        backGroundHart();
        BackGroundGame2022 backGroundGame = new BackGroundGame2022(pane, 1000);
        backGroundGame.backGround1();
        backGroundGame.backGround2();
        backGroundGame.backGround3();
        //>>>>>>>
        rainBackGround();
        BarrierGame barrierGame = new BarrierGame(pane, 700, 100, 100,backGroundGame,backGroundGame,backGroundGame);
        barrierGame.barrier1();
        barrierGame.barrier2();
        barrierGame.barrier3();
        PrizeBarrierGame2022 prizeBarrierGame2022 = new PrizeBarrierGame2022(pane);
        prizeBarrierGame2022.prizeBarrier1();
        prizeBarrierGame2022.prizeBrrier2();
        prizeBarrierGame2022.prizeBrrier3();
        AwardGame awardGame = new AwardGame(pane,prizeBarrierGame2022,prizeBarrierGame2022,prizeBarrierGame2022);
        ImageView gift = awardGame.award1();
        ImageView gift1 = awardGame.award2();
        ImageView gift2 = awardGame.award3();
        CharacterMain2022 characterMain2022 = new CharacterMain2022(pane);
        characterMain2022.character();
        Enemy2_2022 enemy2_2022 = new Enemy2_2022(pane, characterMain2022);
        enemy2_2022.fixedEnemy1();
        Timeline timelineS = enemy2_2022.shotFixedEnemy1();
        enemy2_2022.fixedEnemy2();
        Timeline timelineS1 = enemy2_2022.shotFixedEnemy2();
        enemy2_2022.fixedEnemy3();
        Timeline timelineS2 = enemy2_2022.shotFixedEnemy3();
        Enemy1_2022 enemy1_2022 = new Enemy1_2022(characterMain2022);
        enemy1_2022.createEnemyBird(this);
        Enemy3_2022 enemy3_2022 = new Enemy3_2022(pane);
        enemy3_2022.moveFinalyEnemy1();
        enemy3_2022.shotFinalyEnemy1();
        enemy3_2022.moveFinalyEnemy2();
        enemy3_2022.shotfinalyEnemy2();
        Character2Main_2022 character2Main_2022 = new Character2Main_2022(pane, characterMain2022,barrierGame,
                enemy2_2022,enemy2_2022,enemy2_2022,enemy2_2022,enemy2_2022,enemy2_2022);
        Timeline timelineViweShot = enemy2_2022.checkIntersectShotFixedEmey1(this);
        Timeline timelineViweShot1 = enemy2_2022.checkIntersectShotFixedEmey2(this);
        Timeline timelineViweShot2 = enemy2_2022.checkIntersectShotFixedEmey3(this);
        FoodCharacter foodCharacter = new FoodCharacter(pane, characterMain2022, character2Main_2022);
        foodCharacter.foodCharacter(this);
        Timeline timeline = new Timeline();
        KeyFrame keyFrame = new KeyFrame(Duration.millis(1), actionEvent -> {
            pane.requestFocus();
        });
        timeline.getKeyFrames().add(keyFrame);
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
        pane.setOnKeyPressed(keyEvent -> {
            if (keyEvent.getCode() == KeyCode.D) {
                right(backGroundGame, barrierGame, prizeBarrierGame2022, gift,gift1,gift2,awardGame, enemy2_2022, characterMain2022, enemy1_2022, enemy3_2022, foodCharacter);
            }
            if (keyEvent.getCode() == KeyCode.A) {
                left(backGroundGame, barrierGame, prizeBarrierGame2022,gift,gift1,gift2, awardGame, enemy2_2022, characterMain2022, enemy1_2022, enemy3_2022, foodCharacter);
            }
            if (keyEvent.getCode() == KeyCode.SPACE) {
                shoots(barrierGame, foodCharacter, enemy2_2022, timelineS, timelineS1, timelineS2, characterMain2022, character2Main_2022, timelineViweShot, timelineViweShot1, timelineViweShot2);
            }
            if (keyEvent.getCode() == KeyCode.W) {
                characterMain2022.jumpCharacterMain();
            }
        });
        barrierGame.checkIntersectsCharacterAndRocks(foodCharacter, enemy1_2022, enemy2_2022,prizeBarrierGame2022.getRock1(), prizeBarrierGame2022.getRock2(), prizeBarrierGame2022.getRock3(),characterMain2022.getView(),gift,gift1,gift2,enemy3_2022,enemy3_2022,enemy3_2022,enemy3_2022);
        prizeBarrierGame2022.replaceFood1(gift, characterMain2022.getView());
        prizeBarrierGame2022.replaceFood2(gift1, characterMain2022.getView());
        prizeBarrierGame2022.replaceFood3(gift2, characterMain2022.getView());
        prizeBarrierGame2022.eatFoodRock1(this, gift, characterMain2022.getView());
        prizeBarrierGame2022.eatFoodRock2(this, gift1, characterMain2022.getView());
        prizeBarrierGame2022.eatFoodRock3(this, gift2, characterMain2022.getView());
        enemy1_2022.checkIntersectsBirdEnemy(this, characterMain2022.getView());
        checked1(enemy3_2022, characterMain2022.getView(), timelineViweShot);
        checked2(enemy3_2022, characterMain2022.getView(), timelineViweShot);
    }

    private void buttonClose() {
        buttonClose.setOnAction(actionEvent -> {
            try (FileWriter fileScore=new FileWriter("finalyFileScore.txt",true);
            FileWriter fileMin=new FileWriter("finalyFileMin.txt",true);
            FileWriter fileSec=new FileWriter("finalyFileSec.txt",true);){
                fileScore.write(score.getText()+"\n");
                fileMin.write(min.getText()+"\n");
                fileSec.write(sec.getText()+"\n");
            }catch (IOException e){
                System.out.println(e.getMessage());
            }
            Stage stage=new Stage();
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("FXML4.fxml"));
            fxmlLoader.setController(new HelloController4());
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

    private void rainBackGround() {
        ImageView viewRain1 = new ImageView("E:\\Program Files (x86)\\CODING\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\BackGround\\1810729_12681.gif");
        pane.getChildren().add(viewRain1);
        ImageView viewRain2 = new ImageView("E:\\Program Files (x86)\\CODING\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\BackGround\\1810729_12681.gif");
        viewRain2.setX(300);
        pane.getChildren().add(viewRain2);
        ImageView viewRain3 = new ImageView("E:\\Program Files (x86)\\CODING\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\BackGround\\1810729_12681.gif");
        viewRain3.setX(600);
        pane.getChildren().add(viewRain3);
        ImageView viewRain4 = new ImageView("E:\\Program Files (x86)\\CODING\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\BackGround\\1810729_12681.gif");
        viewRain4.setX(1000);
        pane.getChildren().add(viewRain4);
    }

    public void shoots(BarrierGame barrierGame, FoodCharacter foodCharacter, Enemy2_2022 enemy2, Timeline timelineS, Timeline timelineS1, Timeline timelineS2, CharacterMain character, Character2Main_2022 character2Main, Timeline timelineViweShot, Timeline timelineViweShot1, Timeline timelineViweShot2) {
        if (character.getView().getRotate() == 0) {
            character2Main.createCharacterMain();
            Timeline timeline1 = new Timeline();
            KeyFrame keyFrame1 = new KeyFrame(Duration.millis(1000), actionEvent -> {
                pane.getChildren().remove(character2Main.getView1());
                try {
                    pane.getChildren().add(character.getView());
                } catch (IllegalArgumentException e) {
                }
            });
            timeline1.getKeyFrames().add(keyFrame1);
            timeline1.play();
            ImageView view2 = character2Main.createShootCharacterMain();
            Timeline timeline2 = character2Main.moveShootCharacter(this, view2);
            character2Main.checkInterscetsShotsAndRock3( view2, timeline2);
            Timeline timelineInterscetsShotPersonAndFixedEnemy3 = character2Main.checkInterscetsShotPersonAndFixedEnemy3(timelineViweShot2, view2, timeline2, timelineS2);
            character2Main.checkInterscetsShotsAndRock2(view2, timeline2);
            Timeline timelineInterscetsShotPersonAndFixedEnemy2 = character2Main.checkInterscetsShotsAndFixedEnemy2(timelineViweShot1, view2, timeline2, timelineInterscetsShotPersonAndFixedEnemy3, timelineS1);
            character2Main.checkInterscetsShotsAndRock1( view2, timeline2);
            character2Main.checkInterscetsShotsAndFixedEnemy1(timelineViweShot, view2, timeline2, timelineInterscetsShotPersonAndFixedEnemy3, timelineInterscetsShotPersonAndFixedEnemy2, timelineS);
            character2Main.growUpCharcterMain2Right(foodCharacter);

        }
        if (character.getView().getRotate() == 180) {
            character2Main.createCharacterMainLeft(this);
            Timeline timeline1 = new Timeline();
            KeyFrame keyFrame1 = new KeyFrame(Duration.millis(1000), actionEvent -> {
                pane.getChildren().remove(character2Main.getView1());
                try {
                    pane.getChildren().add(character.getView());
                } catch (IllegalArgumentException e) {
                }
            });
            timeline1.getKeyFrames().add(keyFrame1);
            timeline1.play();
            ImageView view2 = character2Main.createShootCharacterLeft(this);
            Timeline timeline2 = character2Main.moveShootCharacterLeft(this, view2);
            barrierGame.checkInterscetsShotPersonAndRock3Left(view2, timeline2);
            Timeline timelineInterscetsShotPersonAndFixedEnemy2 = enemy2.checkInterscetsShotPersonAndFixedEnemy3Left(this, timelineViweShot2, view2, timeline2, timelineS2);
            barrierGame.checkInterscetsShotPersonAndRock2Left(view2, timeline2);
            Timeline timelineInterscetsShotPersonAndFixedEnemy1 = enemy2.checkInterscetsShotPersonAndFixedEnemy2(this, timelineViweShot1, view2, timeline2, timelineInterscetsShotPersonAndFixedEnemy2, timelineS1);
            barrierGame.checkInterscetsShotsAndRock1Left( view2, timeline2);
            enemy2.checkInterscetsShotsAndFixedEnemy1Left(this, timelineViweShot, view2, timeline2, timelineInterscetsShotPersonAndFixedEnemy2, timelineInterscetsShotPersonAndFixedEnemy1, timelineS);
            character2Main.growUpCharacterMain2Left(foodCharacter);
        }
    }

    private void left(BackGroundGame2022 backGroundGame, BarrierGame barrierGame, PrizeBarrierGame2022 prizeBarrierGame, ImageView gift, ImageView gift1, ImageView gift2, AwardGame awardGame, Enemy2_2022 enemy2, CharacterMain2022 character, Enemy1_2022 enemy1, Enemy3_2022 enemy3, FoodCharacter foodCharacter) {
        Timeline timeline1 = new Timeline();
        KeyFrame keyFrame1 = new KeyFrame(Duration.millis(1), actionEvent -> {
            character.chapCharacter();
            if (character.getView().getX() > enemy2.getViewEnemy1().getX()) {
                enemy2.getViewEnemy1().setRotationAxis(Rotate.Y_AXIS);
                enemy2.getViewEnemy1().setRotate(0);
            }
            if (character.getView().getX() < enemy2.getViewEnemy1().getX()) {
                enemy2.getViewEnemy1().setRotationAxis(Rotate.Y_AXIS);
                enemy2.getViewEnemy1().setRotate(180);
            }
            if (character.getView().getX() > enemy2.getViewEnemy2().getX()) {
                enemy2.getViewEnemy2().setRotationAxis(Rotate.Y_AXIS);
                enemy2.getViewEnemy2().setRotate(0);
            }
            if (character.getView().getX() < enemy2.getViewEnemy2().getX()) {
                enemy2.getViewEnemy2().setRotationAxis(Rotate.Y_AXIS);
                enemy2.getViewEnemy2().setRotate(180);
            }
            if (character.getView().getX() > enemy2.getViewEnemy3().getX()) {
                enemy2.getViewEnemy3().setRotationAxis(Rotate.Y_AXIS);
                enemy2.getViewEnemy3().setRotate(0);
            }
            if (character.getView().getX() < enemy2.getViewEnemy3().getX()) {
                enemy2.getViewEnemy3().setRotationAxis(Rotate.Y_AXIS);
                enemy2.getViewEnemy3().setRotate(180);
            }
            backGroundGame.moveBackGroundLeft();
            foodCharacter.moveFood();
            barrierGame.moveBarrierLeft();
            prizeBarrierGame.movePrizeBarrierLeft();
            awardGame.moveAwardLeft(gift,gift1,gift2);
            enemy2.moveFixedEnemys();
            enemy2.moveShotFixedEnemy();
            enemy3.moveShotFinalyEnemyLeft();
            enemy1.moveBirdEnemyLeft();
            enemy3.moveFinalyEnemyLeft();
        });
        timeline1.getKeyFrames().add(keyFrame1);
        timeline1.play();
        if (backGroundGame.getImageView1().getX() >= 0)
            timeline1.stop();
    }

    private void right(BackGroundGame2022 backGroundGame, BarrierGame barrierGame, PrizeBarrierGame2022 prizeBarrierGame, ImageView gift, ImageView gift1, ImageView gift2, AwardGame awardGame , Enemy2_2022 enemy2, CharacterMain2022 character, Enemy1_2022 enemy1, Enemy3_2022 enemy3, FoodCharacter foodCharacter) {
        Timeline timeline1 = new Timeline();
        KeyFrame keyFrame1 = new KeyFrame(Duration.millis(1), actionEvent -> {
            character.satRastCharacter();
            if (character.getView().getX() < enemy2.getViewEnemy1().getX()) {
                enemy2.getViewEnemy1().setRotationAxis(Rotate.Y_AXIS);
                enemy2.getViewEnemy1().setRotate(180);
            }
            if (character.getView().getX() > enemy2.getViewEnemy1().getX()) {
                enemy2.getViewEnemy1().setRotationAxis(Rotate.Y_AXIS);
                enemy2.getViewEnemy1().setRotate(0);
            }
            if (character.getView().getX() < enemy2.getViewEnemy2().getX()) {
                enemy2.getViewEnemy2().setRotationAxis(Rotate.Y_AXIS);
                enemy2.getViewEnemy2().setRotate(180);
            }
            if (character.getView().getX() > enemy2.getViewEnemy2().getX()) {
                enemy2.getViewEnemy2().setRotationAxis(Rotate.Y_AXIS);
                enemy2.getViewEnemy2().setRotate(0);
            }
            if (character.getView().getX() < enemy2.getViewEnemy3().getX()) {
                enemy2.getViewEnemy3().setRotationAxis(Rotate.Y_AXIS);
                enemy2.getViewEnemy3().setRotate(180);
            }
            if (character.getView().getX() > enemy2.getViewEnemy3().getX()) {
                enemy2.getViewEnemy3().setRotationAxis(Rotate.Y_AXIS);
                enemy2.getViewEnemy3().setRotate(0);
            }
            backGroundGame.moveBackGroundRight();
            foodCharacter.moveFoodRight();
            barrierGame.moveBarriersRight();
            prizeBarrierGame.movePrizeBarrierRight();
            awardGame.moveAwardRight(gift,gift1,gift2);
            enemy2.moveFixedEnemysRight();
            enemy2.moveShotFixedEnemyRight(this);
            enemy3.moveShotFinalyEnemysRight();
            enemy1.moveBirdEnemyRight();
            enemy3.moveFinalyEnemysRight();
        });
        timeline1.getKeyFrames().add(keyFrame1);
        timeline1.play();
        if (backGroundGame.getImageView1().getX() <= -7400)
            timeline1.stop();
    }

    private void backGroundHart() {
        ImageView viewHart = new ImageView("E:\\Program Files (x86)\\CODING\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\BackGround\\giphy-27.gif");
        viewHart.setX(135);
        viewHart.setY(4);
        viewHart.setFitWidth(20);
        viewHart.setFitHeight(20);
        pane.getChildren().add(viewHart);
    }

    private void backGroundTir() {
        ImageView viewFire = new ImageView("E:\\Program Files (x86)\\CODING\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\Tool Character\\fi.gif");
        viewFire.setX(240);
        viewFire.setY(4);
        viewFire.setFitHeight(20);
        viewFire.setFitWidth(20);
        pane.getChildren().add(viewFire);
    }

    private void timerGame() {
        sec.setText(secs + "");
        min.setText(mins + "");
        Timeline timelineTimer = new Timeline();
        KeyFrame keyFrameTimer = new KeyFrame(Duration.millis(1000), actionEvent -> {
            secs++;
            sec.setText(secs + "");
            if (secs == 50) {
                secs = 0;
                mins++;
                min.setText(mins + "");
                if (mins == 59) {
                    mins = 0;
                    secs = 0;
                }
            }
        });
        timelineTimer.getKeyFrames().add(keyFrameTimer);
        timelineTimer.setCycleCount(Timeline.INDEFINITE);
        timelineTimer.play();
    }

    private void createStage() {
        Stage stage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("FXML3.fxml"));
        fxmlLoader.setController(new HelloController3());
        Scene scene = null;
        try {
            scene = new Scene(fxmlLoader.load(), 1530, 800);
        } catch (IOException e) {
            e.printStackTrace();
        }
        stage.setScene(scene);
        stage.show();
        Stage stage1 = (Stage) pane.getScene().getWindow();
        stage1.close();
    }

    private void colorButtons() {
        Timeline timelineColor = new Timeline();
        KeyFrame keyFrameColor = new KeyFrame(Duration.millis(500), actionEvent -> {
            buttonRestart.setTextFill(Color.color(Math.random(), Math.random(), Math.random()));
            buttonClose.setTextFill(Color.color(Math.random(), Math.random(), Math.random()));
        });
        timelineColor.getKeyFrames().add(keyFrameColor);
        timelineColor.setCycleCount(Timeline.INDEFINITE);
        timelineColor.play();
    }


    private void checked2(Enemy3 enemy3, ImageView view, Timeline timelineViweShot) {
        Timeline timelineIntersectsPersonAndFinalyEnemy1 = new Timeline();
        KeyFrame keyFrameIntersectsPersonAndFinalyEnemy1 = new KeyFrame(Duration.millis(1), actionEvent -> {
            pane.requestFocus();
            if (view.intersects(enemy3.getImageViewFinalyEnemy1().getBoundsInLocal())
                    && view.intersects(enemy3.getImageViewShotsFinalyEnemy1().getBoundsInLocal())) {
                timelineIntersectsPersonAndFinalyEnemy1.stop();
                pane.getChildren().remove(view);
                timelineViweShot.stop();
                try (FileWriter fileScore=new FileWriter("finalyFileScore.txt",true);
                     FileWriter fileMin=new FileWriter("finalyFileMin.txt",true);
                     FileWriter fileSec=new FileWriter("finalyFileSec.txt",true);){
                    fileScore.write(score.getText()+"\n");
                    fileMin.write(min.getText()+"\n");
                    fileSec.write(sec.getText()+"\n");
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
                stage.show();
                Stage stage1 = (Stage) pane.getScene().getWindow();
                stage1.close();
            }
        });
        timelineIntersectsPersonAndFinalyEnemy1.getKeyFrames().add(keyFrameIntersectsPersonAndFinalyEnemy1);
        timelineIntersectsPersonAndFinalyEnemy1.setCycleCount(Timeline.INDEFINITE);
        timelineIntersectsPersonAndFinalyEnemy1.play();
    }

    private void checked1(Enemy3 enemy3, ImageView view, Timeline timelineViweShot) {
        Timeline timelineIntersectsPersonAndFinalyEnemy = new Timeline();
        KeyFrame keyFrameIntersectsPersonAndFinalyEnemy = new KeyFrame(Duration.millis(1), actionEvent -> {
            pane.requestFocus();
            if (view.intersects(enemy3.getImageViewFinalyEnemy().getBoundsInLocal())
                    && view.intersects(enemy3.getImageViewShotsFinalyEnemy().getBoundsInLocal())) {
                timelineIntersectsPersonAndFinalyEnemy.stop();
                pane.getChildren().remove(view);
                timelineViweShot.stop();
                try (FileWriter fileScore=new FileWriter("finalyFileScore.txt",true);
                     FileWriter fileMin=new FileWriter("finalyFileMin.txt",true);
                     FileWriter fileSec=new FileWriter("finalyFileSec.txt",true);){
                    fileScore.write(score.getText()+"\n");
                    fileMin.write(min.getText()+"\n");
                    fileSec.write(sec.getText()+"\n");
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
                stage.show();
                Stage stage1 = (Stage) pane.getScene().getWindow();
                stage1.close();
            }
        });
        timelineIntersectsPersonAndFinalyEnemy.getKeyFrames().add(keyFrameIntersectsPersonAndFinalyEnemy);
        timelineIntersectsPersonAndFinalyEnemy.setCycleCount(Timeline.INDEFINITE);
        timelineIntersectsPersonAndFinalyEnemy.play();
    }

}
