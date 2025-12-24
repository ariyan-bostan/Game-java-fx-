package com.example.ariyanapp30;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.transform.Rotate;
import javafx.util.Duration;

public class Enemy3_2022 implements Enemy3 {
    private ImageView imageViewFinalyEnemy = new ImageView("E:\\Program Files (x86)\\CODING\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\Enemy\\dczkbis-defbe22d-1ab1-44ed-b27f-1242377d79d5.gif");
    private ImageView imageViewFinalyEnemy1 = new ImageView("E:\\Program Files (x86)\\CODING\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\Enemy\\dczkbis-defbe22d-1ab1-44ed-b27f-1242377d79d5.gif");
    private  ImageView imageViewShotsFinalyEnemy1 = new ImageView("E:\\Program Files (x86)\\CODING\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\Tool Character\\pngwing.com.png");
    private  ImageView imageViewShotsFinalyEnemy = new ImageView("E:\\Program Files (x86)\\CODING\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\Tool Character\\pngwing.com.png");
    private Pane pane;
    public Enemy3_2022(Pane pane) {
        this.pane=pane;
    }

    public void moveFinalyEnemy1() {
        Timeline timelineFinalyEnemy = new Timeline();
        KeyFrame keyFrameFinalyEnemy = new KeyFrame(Duration.millis(18000), actionEvent -> {
            imageViewFinalyEnemy.setX(1400);
            imageViewFinalyEnemy.setY(680);
            imageViewFinalyEnemy.setFitHeight(120);
            imageViewFinalyEnemy.setFitWidth(120);
            try {
                pane.getChildren().add(imageViewFinalyEnemy);
            } catch (IllegalArgumentException e) {
            }
            Timeline timeline = new Timeline();
            KeyFrame keyFrame1 = new KeyFrame(Duration.millis(50), actionEvent12 -> {
                imageViewFinalyEnemy.setX(imageViewFinalyEnemy.getX() - 1.5);
            });
            timeline.getKeyFrames().add(keyFrame1);
            timeline.setCycleCount(Timeline.INDEFINITE);
            timeline.play();
        });
        timelineFinalyEnemy.getKeyFrames().add(keyFrameFinalyEnemy);
        timelineFinalyEnemy.setCycleCount(Timeline.INDEFINITE);
        timelineFinalyEnemy.play();
    }
    //shak darm
    public void shotFinalyEnemy1() {
        Timeline timelineShotsFinalyEnemy = new Timeline();
        KeyFrame keyFrameShotsFinalyEnemy = new KeyFrame(Duration.millis(1000), actionEvent -> {
            imageViewShotsFinalyEnemy.setX(imageViewFinalyEnemy.getX() - 80);
            imageViewShotsFinalyEnemy.setY(710);
            imageViewShotsFinalyEnemy.setFitWidth(100);
            imageViewShotsFinalyEnemy.setFitHeight(100);
            try {
                pane.getChildren().add(imageViewShotsFinalyEnemy);
            } catch (IllegalArgumentException e) {
            }
            Timeline timeline = new Timeline();
            KeyFrame keyFrame = new KeyFrame(Duration.millis(100), actionEvent14 -> {
                imageViewShotsFinalyEnemy.setX(imageViewShotsFinalyEnemy.getX() - .25);
            });
            timeline.getKeyFrames().add(keyFrame);
            timeline.setCycleCount(Timeline.INDEFINITE);
            timeline.play();
        });
        timelineShotsFinalyEnemy.getKeyFrames().add(keyFrameShotsFinalyEnemy);
        timelineShotsFinalyEnemy.setCycleCount(Timeline.INDEFINITE);
        timelineShotsFinalyEnemy.play();
    }
    public void moveFinalyEnemy2() {
        Timeline timelineFinalyEnemy1 = new Timeline();
        KeyFrame keyFrameFinalyEnemy1 = new KeyFrame(Duration.millis(20000), actionEvent -> {
            imageViewFinalyEnemy1.setX(300);
            imageViewFinalyEnemy1.setY(680);
            imageViewFinalyEnemy1.setFitHeight(120);
            imageViewFinalyEnemy1.setFitWidth(120);
            imageViewFinalyEnemy1.setRotationAxis(Rotate.Y_AXIS);
            imageViewFinalyEnemy1.setRotate(180);
            try {
                pane.getChildren().add(imageViewFinalyEnemy1);
            } catch (IllegalArgumentException e) {
            }
            Timeline timeline = new Timeline();
            KeyFrame keyFrame1 = new KeyFrame(Duration.millis(50), actionEvent12 -> {
                imageViewFinalyEnemy1.setX(imageViewFinalyEnemy1.getX() + 1.5);
            });
            timeline.getKeyFrames().add(keyFrame1);
            timeline.setCycleCount(Timeline.INDEFINITE);
            timeline.play();
        });
        timelineFinalyEnemy1.getKeyFrames().add(keyFrameFinalyEnemy1);
        timelineFinalyEnemy1.setCycleCount(Timeline.INDEFINITE);
        timelineFinalyEnemy1.play();
    }


    public void shotfinalyEnemy2() {
        Timeline timelineShotsFinalyEnemy1 = new Timeline();
        KeyFrame keyFrameShotsFinalyEnemy1 = new KeyFrame(Duration.millis(1000), actionEvent -> {
            imageViewShotsFinalyEnemy1.setX(imageViewFinalyEnemy1.getX() + 80);
            imageViewShotsFinalyEnemy1.setY(710);
            imageViewShotsFinalyEnemy1.setFitWidth(100);
            imageViewShotsFinalyEnemy1.setFitHeight(100);
            imageViewShotsFinalyEnemy1.setRotationAxis(Rotate.Y_AXIS);
            imageViewShotsFinalyEnemy1.setRotate(180);
            try {
                pane.getChildren().add(imageViewShotsFinalyEnemy1);
            } catch (IllegalArgumentException e) {
            }
            Timeline timeline = new Timeline();
            KeyFrame keyFrame = new KeyFrame(Duration.millis(100), actionEvent14 -> {
                imageViewShotsFinalyEnemy1.setX(imageViewShotsFinalyEnemy1.getX() + .25);
            });
            timeline.getKeyFrames().add(keyFrame);
            timeline.setCycleCount(Timeline.INDEFINITE);
            timeline.play();
        });
        timelineShotsFinalyEnemy1.getKeyFrames().add(keyFrameShotsFinalyEnemy1);
        timelineShotsFinalyEnemy1.setCycleCount(Timeline.INDEFINITE);
        timelineShotsFinalyEnemy1.play();
    }





    public  void moveFinalyEnemyLeft() {
        imageViewFinalyEnemy.setX(imageViewFinalyEnemy.getX() + 1.5);
        imageViewFinalyEnemy1.setX(imageViewFinalyEnemy1.getX() + 5.5);
    }

    public  void moveShotFinalyEnemyLeft() {
        imageViewShotsFinalyEnemy.setX(imageViewShotsFinalyEnemy.getX() + 5.5);
        imageViewShotsFinalyEnemy1.setX(imageViewShotsFinalyEnemy1.getX() + 5.5);
    }

    public  void moveFinalyEnemysRight() {
        imageViewFinalyEnemy.setX(imageViewFinalyEnemy.getX() - 5.5);
        imageViewFinalyEnemy1.setX(imageViewFinalyEnemy1.getX() - 2.5);
    }

    public  void moveShotFinalyEnemysRight() {
        imageViewShotsFinalyEnemy.setX(imageViewShotsFinalyEnemy.getX() - 5.5);
        imageViewShotsFinalyEnemy1.setX(imageViewShotsFinalyEnemy1.getX() - 2.5);
    }

    @Override
    public ImageView getImageViewFinalyEnemy() {
        return imageViewFinalyEnemy;
    }

    @Override
    public ImageView getImageViewFinalyEnemy1() {
        return imageViewFinalyEnemy1;
    }

    @Override
    public ImageView getImageViewShotsFinalyEnemy1() {
        return imageViewShotsFinalyEnemy1;
    }

    @Override
    public ImageView getImageViewShotsFinalyEnemy() {
        return imageViewShotsFinalyEnemy;
    }
}
