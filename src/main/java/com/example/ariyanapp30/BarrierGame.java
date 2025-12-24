package com.example.ariyanapp30;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

public class BarrierGame {

    private GetImageView1Able view1Able;
    private GetImageView2Able view2Able;
    private GetImageView3Able view3Able;
    private ImageView rock;
    private ImageView rock1;
    private ImageView rock2;
    private ImageView rock3;
    private Pane pane;
    private int y;
    private int height;
    private int width;


    public BarrierGame(Pane pane, int y, int height, int width,GetImageView1Able view1Able,GetImageView2Able view2Able,GetImageView3Able view3Able) {

        this.view1Able=view1Able;
        this.view2Able=view2Able;
        this.view3Able=view3Able;
        this.pane = pane;
        this.y=y;
        this.height=height;
        this.width=width;
    }

    public  void barrier1() {
        rock1 = rock(2000);

    }
    public  void barrier2() {
         rock2 = rock(4000);

    }
    public  void barrier3() {
        rock3 = rock(6000);

    }
    public void moveBarrierLeft() {
        rock1.setX(rock1.getX() + 5.5);
        rock2.setX(rock2.getX() + 5.5);
        rock3.setX(rock3.getX() + 5.5);
    }

    public void moveBarriersRight() {
        rock1.setX(rock1.getX() - 5.5);
        rock2.setX(rock2.getX() - 5.5);
        rock3.setX(rock3.getX() - 5.5);
    }
    public  void checkIntersectsCharacterAndRocks(FoodCharacter foodCharacter,
                                                  Enemy1 enemy1, Enemy2 enemy2,
                                                  ImageView giftRock, ImageView giftRock1,
                                                  ImageView giftRock2, ImageView view,
                                                  ImageView gift1,ImageView gift2,ImageView gift3,
                                                  GetImageViewFinalyEnemyAble enemyAble,
                                                  GetImageViewFinalyEnemy1Able enemy1Able,
                                                  GetImageViewShotsFinalyEnemyAble shotsFinalyEnemyAble,
                                                  GetImageViewShotsFinalyEnemy1Able shotsFinalyEnemy1Able) {
        Timeline timeline2 = new Timeline();
        KeyFrame keyFrame2 = new KeyFrame(Duration.millis(1), actionEvent -> {
            pane.requestFocus();
            if (view.getRotate() == 0)
                if (view.getX() < rock1.getX() || view.getX() < rock2.getX() || view.getX() < rock3.getX()) {
                    if (view.intersects(rock1.getBoundsInLocal())) {
                        view.setX(rock1.getX() - 100);
                        moveBackGrounds(view1Able.getImageView1(),view2Able.getImageView2(),view3Able.getImageView3(), 5.5, 5.5, 5.5);
                        foodCharacter.getViewFood().setX(foodCharacter.getViewFood().getX() + 5.5);
                        rock1.setX(rock1.getX() + 5.5);
                        rock2.setX(rock2.getX() + 5.5);
                        rock3.setX(rock3.getX() + 5.5);
                        giftRock.setX(giftRock.getX() + 5.5);
                        giftRock1.setX(giftRock1.getX() + 5.5);
                        giftRock2.setX(giftRock2.getX() + 5.5);
//                        awardGame.award1().setX(awardGame.award1().getX() + 5.5);
//                        awardGame.award2().setX(awardGame.award2().getX() + 5.5);
//                        awardGame.award3().setX(awardGame.award3().getX() + 5.5);
                        gift1.setX(gift1.getX() + 5.5);
                        gift2.setX(gift2.getX() + 5.5);
                        gift3.setX(gift3.getX() + 5.5);
                        enemy1.getImageViewEnemy().setX(enemy1.getImageViewEnemy().getX() + 5.5);
                        enemyAble.getImageViewFinalyEnemy().setX(enemyAble.getImageViewFinalyEnemy().getX() + 5.5);
                        enemy1Able.getImageViewFinalyEnemy1().setX(enemy1Able.getImageViewFinalyEnemy1().getX() + 5.5);
                        shotsFinalyEnemyAble.getImageViewShotsFinalyEnemy().setX(shotsFinalyEnemyAble.getImageViewShotsFinalyEnemy().getX() + 5.5);
                        shotsFinalyEnemy1Able.getImageViewShotsFinalyEnemy1().setX(shotsFinalyEnemy1Able.getImageViewShotsFinalyEnemy1().getX() + 5.5);
                        enemy2.getViewEnemy1().setX(enemy2.getViewEnemy1().getX() + 5.5);
                        enemy2.getViewEnemy2().setX(enemy2.getViewEnemy2().getX() + 5.5);
                        enemy2.getViewEnemy3().setX(enemy2.getViewEnemy3().getX() + 5.5);
                        enemy2.getViewShot().setX(enemy2.getViewShot().getX() + 5.5);
                        enemy2.getViewShot1().setX(enemy2.getViewShot1().getX() + 5.5);
                        enemy2.getViewShot2().setX(enemy2.getViewShot2().getX() + 5.5);
                    }
                    if (view.intersects(rock2.getBoundsInLocal())) {
                        view.setX(rock2.getX() - 100);
                        view1Able.getImageView1().setX(view1Able.getImageView1().getX() + 5.5);
                        view2Able.getImageView2().setX(view2Able.getImageView2().getX() + 5.5);
                        view3Able.getImageView3().setX(view3Able.getImageView3().getX() + 5.5);
                        foodCharacter.getViewFood().setX(foodCharacter.getViewFood().getX() + 5.5);
                        rock1.setX(rock1.getX() + 5.5);
                        rock2.setX(rock2.getX() + 5.5);
                        rock3.setX(rock3.getX() + 5.5);
                        giftRock.setX(giftRock.getX() + 5.5);
                        giftRock1.setX(giftRock1.getX() + 5.5);
                        giftRock2.setX(giftRock2.getX() + 5.5);
                        gift1.setX(gift1.getX() + 5.5);
                        gift2.setX(gift2.getX() + 5.5);
                        gift3.setX(gift3.getX() + 5.5);
//                        awardGame.award1().setX(awardGame.award1().getX() + 5.5);
//                        awardGame.award2().setX(awardGame.award2().getX() + 5.5);
//                        awardGame.award3().setX(awardGame.award3().getX() + 5.5);
                        enemy2.getViewEnemy1().setX(enemy2.getViewEnemy1().getX() + 5.5);
                        enemy2.getViewEnemy2().setX(enemy2.getViewEnemy2().getX() + 5.5);
                        enemy2.getViewEnemy3().setX(enemy2.getViewEnemy3().getX() + 5.5);
                        enemy1.getImageViewEnemy().setX(enemy1.getImageViewEnemy().getX() + 5.5);
                        enemyAble.getImageViewFinalyEnemy().setX(enemyAble.getImageViewFinalyEnemy().getX() + 5.5);
                        enemy1Able.getImageViewFinalyEnemy1().setX(enemy1Able.getImageViewFinalyEnemy1().getX() + 5.5);
                        shotsFinalyEnemyAble.getImageViewShotsFinalyEnemy().setX(shotsFinalyEnemyAble.getImageViewShotsFinalyEnemy().getX() + 2.5);
                        shotsFinalyEnemy1Able.getImageViewShotsFinalyEnemy1().setX(shotsFinalyEnemy1Able.getImageViewShotsFinalyEnemy1().getX() + 2.5);
                        enemy2.getViewShot().setX(enemy2.getViewShot().getX() + 5.5);
                        enemy2.getViewShot1().setX(enemy2.getViewShot1().getX() + 5.5);
                        enemy2.getViewShot2().setX(enemy2.getViewShot2().getX() + 5.5);
                    }
                    if (view.intersects(rock3.getBoundsInLocal())) {
                        view.setX(rock3.getX() - 100);
                        view1Able.getImageView1().setX(view1Able.getImageView1().getX() + 5.5);
                        view2Able.getImageView2().setX(view2Able.getImageView2().getX() + 5.5);
                        view3Able.getImageView3().setX(view3Able.getImageView3().getX() + 5.5);
                        foodCharacter.getViewFood().setX(foodCharacter.getViewFood().getX() + 5.5);
                        rock1.setX(rock1.getX() + 5.5);
                        rock2.setX(rock2.getX() + 5.5);
                        rock3.setX(rock3.getX() + 5.5);
                        giftRock.setX(giftRock.getX() + 5.5);
                        giftRock1.setX(giftRock1.getX() + 5.5);
                        giftRock2.setX(giftRock2.getX() + 5.5);
                        gift1.setX(gift1.getX() + 5.5);
                        gift2.setX(gift2.getX() + 5.5);
                        gift3.setX(gift3.getX() + 5.5);
//                        awardGame.award1().setX(awardGame.award1().getX() + 5.5);
//                        awardGame.award2().setX(awardGame.award2().getX() + 5.5);
//                        awardGame.award3().setX(awardGame.award3().getX() + 5.5);
                        enemy2.getViewEnemy1().setX(enemy2.getViewEnemy1().getX() + 5.5);
                        enemy2.getViewEnemy2().setX(enemy2.getViewEnemy2().getX() + 5.5);
                        enemy2.getViewEnemy3().setX(enemy2.getViewEnemy3().getX() + 5.5);
                        enemy1.getImageViewEnemy().setX(enemy1.getImageViewEnemy().getX() + 5.5);
                        enemyAble.getImageViewFinalyEnemy().setX(enemyAble.getImageViewFinalyEnemy().getX() + 5.5);
                        enemy1Able.getImageViewFinalyEnemy1().setX(enemy1Able.getImageViewFinalyEnemy1().getX() + 2.5);
                        shotsFinalyEnemyAble.getImageViewShotsFinalyEnemy().setX(shotsFinalyEnemyAble.getImageViewShotsFinalyEnemy().getX() + 2.5);
                        shotsFinalyEnemy1Able.getImageViewShotsFinalyEnemy1().setX(shotsFinalyEnemy1Able.getImageViewShotsFinalyEnemy1().getX() + 2.5);
                        enemy2.getViewShot().setX(enemy2.getViewShot().getX() + 5.5);
                        enemy2.getViewShot1().setX(enemy2.getViewShot1().getX() + 5.5);
                        enemy2.getViewShot2().setX(enemy2.getViewShot2().getX() + 5.5);
                    }
                }
            if (view.getRotate() == 180)
                if (view.getX() > rock1.getX() || view.getX() > rock2.getX() || view.getX() > rock3.getX()) {
                    if (view.intersects(rock1.getBoundsInLocal())) {
                        view.setX(rock1.getX() + 100);
                        view1Able.getImageView1().setX(view1Able.getImageView1().getX() - 5.5);
                        view2Able.getImageView2().setX(view2Able.getImageView2().getX() - 5.5);
                        view3Able.getImageView3().setX(view3Able.getImageView3().getX() - 5.5);
                        foodCharacter.getViewFood().setX(foodCharacter.getViewFood().getX() - 5.5);
                        rock1.setX(rock1.getX() - 5.5);
                        rock2.setX(rock2.getX() - 5.5);
                        rock3.setX(rock3.getX() - 5.5);
                        giftRock.setX(giftRock.getX() - 5.5);
                        giftRock1.setX(giftRock1.getX() - 5.5);
                        giftRock2.setX(giftRock2.getX() - 5.5);
                        gift1.setX(gift1.getX() - 5.5);
                        gift2.setX(gift2.getX() - 5.5);
                        gift3.setX(gift3.getX() - 5.5);
//                        awardGame.award1().setX(awardGame.award1().getX() - 5.5);
//                        awardGame.award2().setX(awardGame.award2().getX() - 5.5);
//                        awardGame.award3().setX(awardGame.award3().getX() - 5.5);
                        enemy1.getImageViewEnemy().setX(enemy1.getImageViewEnemy().getX() - 1.5);
                        enemyAble.getImageViewFinalyEnemy().setX(enemyAble.getImageViewFinalyEnemy().getX() - 1.5);
                        enemy1Able.getImageViewFinalyEnemy1().setX(enemy1Able.getImageViewFinalyEnemy1().getX() - 2.5);
                        shotsFinalyEnemyAble.getImageViewShotsFinalyEnemy().setX(shotsFinalyEnemyAble.getImageViewShotsFinalyEnemy().getX() - 1.5);
                        shotsFinalyEnemy1Able.getImageViewShotsFinalyEnemy1().setX(shotsFinalyEnemy1Able.getImageViewShotsFinalyEnemy1().getX() - 2.5);
                        enemy2.getViewEnemy1().setX(enemy2.getViewEnemy1().getX() - 5.5);
                        enemy2.getViewEnemy2().setX(enemy2.getViewEnemy2().getX() - 5.5);
                        enemy2.getViewEnemy3().setX(enemy2.getViewEnemy3().getX() - 5.5);
                        enemy2.getViewShot().setX(enemy2.getViewShot().getX() - 5.5);
                        enemy2.getViewShot1().setX(enemy2.getViewShot1().getX() - 5.5);
                        enemy2.getViewShot2().setX(enemy2.getViewShot2().getX() - 5.5);

                    }
                    if (view.intersects(rock2.getBoundsInLocal())) {
                        view.setX(rock2.getX() + 100);
                        view1Able.getImageView1().setX(view1Able.getImageView1().getX() - 5.5);
                        view2Able.getImageView2().setX(view2Able.getImageView2().getX() - 5.5);
                        view3Able.getImageView3().setX(view3Able.getImageView3().getX() - 5.5);
                        foodCharacter.getViewFood().setX(foodCharacter.getViewFood().getX() - 5.5);
                        rock1.setX(rock1.getX() - 5.5);
                        rock2.setX(rock2.getX() - 5.5);
                        rock3.setX(rock3.getX() - 5.5);
                        giftRock.setX(giftRock.getX() - 5.5);
                        giftRock1.setX(giftRock1.getX() - 5.5);
                        giftRock2.setX(giftRock2.getX() - 5.5);
                        gift1.setX(gift1.getX() - 5.5);
                        gift2.setX(gift2.getX() - 5.5);
                        gift3.setX(gift3.getX() - 5.5);
//                        awardGame.award1().setX(awardGame.award1().getX() - 5.5);
//                        awardGame.award2().setX(awardGame.award2().getX() - 5.5);
//                        awardGame.award3().setX(awardGame.award3().getX() - 5.5);
                        enemy2.getViewEnemy1().setX(enemy2.getViewEnemy1().getX() - 5.5);
                        enemy2.getViewEnemy2().setX(enemy2.getViewEnemy2().getX() - 5.5);
                        enemy2.getViewEnemy3().setX(enemy2.getViewEnemy3().getX() - 5.5);
                        enemy1.getImageViewEnemy().setX(enemy1.getImageViewEnemy().getX() - 1.5);
                        enemyAble.getImageViewFinalyEnemy().setX(enemyAble.getImageViewFinalyEnemy().getX() - 1.5);
                        enemy1Able.getImageViewFinalyEnemy1().setX(enemy1Able.getImageViewFinalyEnemy1().getX() - 2.5);
                        shotsFinalyEnemyAble.getImageViewShotsFinalyEnemy().setX(shotsFinalyEnemyAble.getImageViewShotsFinalyEnemy().getX() - 1.5);
                        shotsFinalyEnemy1Able.getImageViewShotsFinalyEnemy1().setX(shotsFinalyEnemy1Able.getImageViewShotsFinalyEnemy1().getX() - 2.5);
                        enemy2.getViewShot().setX(enemy2.getViewShot().getX() - 5.5);
                        enemy2.getViewShot1().setX(enemy2.getViewShot1().getX() - 5.5);
                        enemy2.getViewShot2().setX(enemy2.getViewShot2().getX() - 5.5);
                    }
                    if (view.intersects(rock3.getBoundsInLocal())) {
                        view.setX(rock3.getX() + 100);
                        view1Able.getImageView1().setX(view1Able.getImageView1().getX() - 5.5);
                        view2Able.getImageView2().setX(view2Able.getImageView2().getX() - 5.5);
                        view3Able.getImageView3().setX(view3Able.getImageView3().getX() - 5.5);
                        foodCharacter.getViewFood().setX(foodCharacter.getViewFood().getX() - 5.5);
                        rock1.setX(rock1.getX() - 5.5);
                        rock2.setX(rock2.getX() - 5.5);
                        rock3.setX(rock3.getX() - 5.5);
                        giftRock.setX(giftRock.getX() - 5.5);
                        giftRock1.setX(giftRock1.getX() - 5.5);
                        giftRock2.setX(giftRock2.getX() - 5.5);
                        gift1.setX(gift1.getX() - 5.5);
                        gift2.setX(gift2.getX() - 5.5);
                        gift3.setX(gift3.getX() - 5.5);
//                        awardGame.award1().setX(awardGame.award1().getX() - 5.5);
//                        awardGame.award2().setX(awardGame.award2().getX() - 5.5);
//                        awardGame.award3().setX(awardGame.award3().getX() - 5.5);


                        enemy2.getViewEnemy1().setX(enemy2.getViewEnemy1().getX() - 5.5);
                        enemy2.getViewEnemy2().setX(enemy2.getViewEnemy2().getX() - 5.5);
                        enemy2.getViewEnemy3().setX(enemy2.getViewEnemy3().getX() - 5.5);
                        enemy1.getImageViewEnemy().setX(enemy1.getImageViewEnemy().getX() - 1.5);
                        enemyAble.getImageViewFinalyEnemy().setX(enemyAble.getImageViewFinalyEnemy().getX() - 1.5);
                        enemy1Able.getImageViewFinalyEnemy1().setX(enemy1Able.getImageViewFinalyEnemy1().getX() - 2.5);
                        shotsFinalyEnemyAble.getImageViewShotsFinalyEnemy().setX(shotsFinalyEnemyAble.getImageViewShotsFinalyEnemy().getX() - 1.5);
                        shotsFinalyEnemy1Able.getImageViewShotsFinalyEnemy1().setX(shotsFinalyEnemy1Able.getImageViewShotsFinalyEnemy1().getX() - 2.5);
                        enemy2.getViewShot().setX(enemy2.getViewShot().getX() - 5.5);
                        enemy2.getViewShot1().setX(enemy2.getViewShot1().getX() - 5.5);
                        enemy2.getViewShot2().setX(enemy2.getViewShot2().getX() - 5.5);
                    }
                }
        });
        timeline2.getKeyFrames().add(keyFrame2);
        timeline2.setCycleCount(Timeline.INDEFINITE);
        timeline2.play();
    }

    private  void moveBackGrounds(ImageView backGround1, ImageView backGround2, ImageView backGround3, double v, double v2, double v3) {
        backGround1.setX(backGround1.getX() + v);
        backGround2.setX(backGround2.getX() + v2);
        backGround3.setX(backGround3.getX() + v3);
    }

    public void checkInterscetsShotsAndRock1Left(ImageView view2, Timeline timeline2) {
        checking(rock1, view2, timeline2);
    }

    public void checkInterscetsShotPersonAndRock2Left( ImageView view2, Timeline timeline2) {
        checking(rock2, view2, timeline2);
    }

    public void checkInterscetsShotPersonAndRock3Left( ImageView view2, Timeline timeline2) {
        checking(rock3, view2, timeline2);
    }
    private ImageView rock( int i) {
        rock = new ImageView("E:\\Program Files (x86)\\CODING\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\Barriers\\pngwing.com.png");
        rock.setX(i);
        rock.setY(y);
        rock.setFitHeight(height);
        rock.setFitWidth(width);
        pane.getChildren().add(rock);
        return rock;
    }
    private  void checking(ImageView rocks, ImageView character, Timeline timeline) {
        Timeline timelineInterscetsShotsAndRock = new Timeline();
        KeyFrame keyFrameInterscetsShotsAndRock = new KeyFrame(Duration.millis(1), actionEvent -> {
            pane.requestFocus();
            if (character.intersects(rocks.getBoundsInParent())) {
                timeline.stop();
                pane.getChildren().remove(character);
            }
        });
        timelineInterscetsShotsAndRock.getKeyFrames().add(keyFrameInterscetsShotsAndRock);
        timelineInterscetsShotsAndRock.setCycleCount(Timeline.INDEFINITE);
        timelineInterscetsShotsAndRock.play();
    }

    public ImageView getRock1() {
        return rock1;
    }

    public ImageView getRock2() {
        return rock2;
    }

    public ImageView getRock3() {
        return rock3;
    }
}
