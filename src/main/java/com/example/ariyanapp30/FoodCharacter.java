package com.example.ariyanapp30;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

public class FoodCharacter {
    private Character2Main character2Main;
    private ImageView viewFood = new ImageView("E:\\Program Files (x86)\\CODING\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\Tool Character\\scratch-studio-760324.gif");
    private CharacterMain characterMain;
    private Pane pane;

    public FoodCharacter(Pane pane,CharacterMain characterMain,Character2Main character2Main) {
        this.character2Main=character2Main;
        this.characterMain=characterMain;
        this.pane = pane;
    }

    public  void foodCharacter(HelloController3 helloController3) {
        Timeline timelineGetFood = new Timeline();
        KeyFrame keyFrameGetFood = new KeyFrame(Duration.millis(5000), actionEvent -> {
            viewFood.setX(Math.random() * 8000);
            viewFood.setY(750);
            viewFood.setFitWidth(50);
            viewFood.setFitHeight(50);
            try {
                pane.getChildren().add(viewFood);
            } catch (IllegalArgumentException e) {

            }
            Timeline timeline = new Timeline();
            KeyFrame keyFrame = new KeyFrame(Duration.millis(1), actionEvent1 -> {
                pane.requestFocus();
                if (viewFood.intersects(characterMain.getView().getBoundsInParent())) {
                    pane.getChildren().remove(viewFood);
                    characterMain.getView().setY(characterMain.getView().getY() - .3);
                    characterMain.getView().setFitWidth(characterMain.getView().getFitWidth() + .3);
                    characterMain.getView().setFitHeight(characterMain.getView().getFitHeight() + .3);
                    character2Main.getView1().setY(character2Main.getView1().getY() - .3);
                    character2Main.getView1().setFitWidth(character2Main.getView1().getFitWidth() + .3);
                    character2Main.getView1().setFitHeight(character2Main.getView1().getFitHeight() + .3);
                    helloController3.scores++;
                    helloController3.score.setText(helloController3.scores+"");
                    helloController3.shoots++;
                    helloController3.tir.setText(helloController3.shoots+"");
                    timeline.stop();
                }
            });
            timeline.getKeyFrames().add(keyFrame);
            timeline.setCycleCount(Timeline.INDEFINITE);
            timeline.play();
        });
        timelineGetFood.getKeyFrames().add(keyFrameGetFood);
        timelineGetFood.setCycleCount(Timeline.INDEFINITE);
        timelineGetFood.play();
    }

    public  void moveFood() {
        viewFood.setX(viewFood.getX() + 5.5);
    }

    public  void moveFoodRight() {
        viewFood.setX(viewFood.getX() - 5.5);
    }
    public ImageView getViewFood() {
        return viewFood;
    }
}
