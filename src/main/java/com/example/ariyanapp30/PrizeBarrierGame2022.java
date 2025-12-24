package com.example.ariyanapp30;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

public class PrizeBarrierGame2022 extends Object2 implements PrizeBarrierGame {
    private ImageView giftRock = new ImageView("E:\\Program Files (x86)\\CODING\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\Barriers\\giftRack.png");
    private ImageView rock1;
    private ImageView rock2;
    private ImageView rock3;
    private Pane pane;

    public PrizeBarrierGame2022(Pane pane) {
        this.pane = pane;
    }


    public void prizeBarrier1() {
        rock1=getImageView(1000);

    }

    public void prizeBrrier2() {
       rock2= getImageView(3000);

    }

    public void prizeBrrier3() {
        rock3=getImageView(5000);
    }

    public void movePrizeBarrierRight() {
        rock1.setX(rock1.getX() - 5.5);

        rock2.setX(rock2.getX() - 5.5);
        rock3.setX(rock3.getX() - 5.5);
    }

    public void movePrizeBarrierLeft() {
        rock1.setX(rock1.getX() + 5.5);
        rock2.setX(rock2.getX() + 5.5);
        rock3.setX(rock3.getX() + 5.5);
    }

    public void eatFoodRock3(HelloController3 helloController3,ImageView gift, ImageView view) {
        Timeline timeline6 = new Timeline();
        KeyFrame keyFrame6 = new KeyFrame(Duration.millis(1), actionEvent -> {
            helloController3.pane.requestFocus();
            if (view.intersects(gift.getBoundsInLocal())) {
                helloController3.pane.getChildren().remove(gift);
                view.setY(view.getY() - .3);
                view.setFitWidth(view.getFitWidth() + .3);
                view.setFitHeight(view.getFitHeight() + .3);
                helloController3.scores++;
                helloController3.score.setText(helloController3.scores + "");
                timeline6.stop();
            }
        });

        timeline6.getKeyFrames().add(keyFrame6);
        timeline6.setCycleCount(Timeline.INDEFINITE);
        timeline6.play();
    }

    public void eatFoodRock2(HelloController3 helloController3,ImageView gift, ImageView view) {
        Timeline timeline5 = new Timeline();
        KeyFrame keyFrame5 = new KeyFrame(Duration.millis(1), actionEvent -> {
            if (view.getRotate() == 0)
                if (view.intersects(gift.getBoundsInLocal())) {
                    helloController3.pane.getChildren().remove(gift);
                    view.setY(view.getY() - .3);
                    view.setFitWidth(view.getFitWidth() + .3);
                    view.setFitHeight(view.getFitHeight() + .3);
                    helloController3.scores++;
                    helloController3.score.setText(helloController3.scores + "");
                    timeline5.stop();
                }
        });
        timeline5.getKeyFrames().add(keyFrame5);
        timeline5.setCycleCount(Timeline.INDEFINITE);
        timeline5.play();
    }

    public void eatFoodRock1(HelloController3 helloController3,ImageView gift, ImageView view) {

        Timeline timeline4 = new Timeline();
        KeyFrame keyFrame4 = new KeyFrame(Duration.millis(1), actionEvent -> {
            pane.requestFocus();
            if (view.intersects(gift.getBoundsInLocal())) {
                pane.getChildren().remove(gift);
                view.setY(view.getY() - .3);
                view.setFitWidth(view.getFitWidth() + .3);
                view.setFitHeight(view.getFitHeight() + .3);
                helloController3.scores++;
                helloController3.score.setText(helloController3.scores + "");
                helloController3.shoots++;
                helloController3.tir.setText(helloController3.shoots + "");
                timeline4.stop();
            }
        });
        timeline4.getKeyFrames().add(keyFrame4);
        timeline4.setCycleCount(Timeline.INDEFINITE);
        timeline4.play();
    }

    public void replaceFood3(ImageView gift, ImageView view) {
        Timeline timeline44 = new Timeline();
        KeyFrame keyFrame44 = new KeyFrame(Duration.millis(1), actionEvent -> {
            pane.requestFocus();
            if (view.intersects(getRock3().getBoundsInLocal())) {
                pane.getChildren().remove(getRock3());
                try {
                    pane.getChildren().add(gift);
                } catch (IllegalArgumentException e) {
                }
                timeline44.stop();
            }

        });
        timeline44.getKeyFrames().add(keyFrame44);
        timeline44.setCycleCount(Timeline.INDEFINITE);
        timeline44.play();
    }

    public void replaceFood2(ImageView gift, ImageView view) {
        Timeline timeline33 = new Timeline();
        KeyFrame keyFrame33 = new KeyFrame(Duration.millis(1), actionEvent -> {
            pane.requestFocus();
            if (view.intersects(getRock2().getBoundsInLocal())) {
                pane.getChildren().remove(getRock2());
                try {
                    pane.getChildren().add(gift);
                } catch (IllegalArgumentException e) {
                }
                timeline33.stop();
            }
        });
        timeline33.getKeyFrames().add(keyFrame33);
        timeline33.setCycleCount(Timeline.INDEFINITE);
        timeline33.play();
    }

    public void replaceFood1(ImageView gift, ImageView view) {
        Timeline timeline3 = new Timeline();
        KeyFrame keyFrame3 = new KeyFrame(Duration.millis(1), actionEvent -> {
            pane.requestFocus();
            if (view.intersects(getRock1().getBoundsInLocal())) {
                pane.getChildren().remove(getRock1());
                try {
                    pane.getChildren().add(gift);
                } catch (IllegalArgumentException e) {
                }
                timeline3.stop();
            }
        });
        timeline3.getKeyFrames().add(keyFrame3);
        timeline3.setCycleCount(Timeline.INDEFINITE);
        timeline3.play();
    }

    private ImageView getImageView(int i) {
        ImageView giftRock = new ImageView("E:\\Program Files (x86)\\CODING\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\Barriers\\giftRack.png");
        giftRock.setX(i);
        giftRock.setY(750);
        giftRock.setFitHeight(50);
        giftRock.setFitWidth(50);
        pane.getChildren().add(giftRock);
        return giftRock;
    }
    public ImageView getGiftRock() {
        return giftRock;
    }
    @Override
    public ImageView getRock1() {
        return rock1;
    }

    @Override
    public ImageView getRock2() {
        return rock2;
    }

    @Override
    public ImageView getRock3() {
        return rock3;
    }
}
