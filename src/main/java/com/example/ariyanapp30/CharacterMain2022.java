package com.example.ariyanapp30;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.event.EventHandler;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.transform.Rotate;
import javafx.util.Duration;

public class CharacterMain2022 implements CharacterMain {
    private Pane pane;


    private ImageView view = new ImageView("E:\\Program Files (x86)\\CODING\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\Character Main\\person1.png");

    public CharacterMain2022(Pane pane) {
        this.pane = pane;
    }
    public void character() {
        view.setX(700);
        view.setY(689);
        view.setFitHeight(100);
        view.setFitWidth(100);
        pane.getChildren().add(view);

    }

    public void jumpCharacterMain() {
        Timeline timeline1 = new Timeline();
        KeyValue keyValue = new KeyValue(view.yProperty(), view.getY() - 200);
        EventHandler handler = event -> {
            view.setY(view.getY() + 200);
        };
        KeyFrame keyFrame1 = new KeyFrame(Duration.millis(3000), handler, keyValue);
        timeline1.getKeyFrames().add(keyFrame1);
        timeline1.play();
    }
    public  void satRastCharacter() {
        view.setRotationAxis(Rotate.Y_AXIS);
        view.setRotate(0);
    }
    public  void chapCharacter() {
        view.setRotationAxis(Rotate.Y_AXIS);
        view.setRotate(180);
    }
    @Override
    public ImageView getView() {
        return view;
    }
}
