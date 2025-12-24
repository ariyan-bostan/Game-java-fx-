package com.example.ariyanapp30;

import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class AwardGame {
    private CanGetRock1 rock1;
    private CanGetRock2 rock2;
    private CanGetRock3 rock3;
    private Pane pane;

    public AwardGame(Pane pane,CanGetRock1 rock1,CanGetRock2 rock2,CanGetRock3 rock3) {
        this.pane = pane;
        this.rock1=rock1;
        this.rock2=rock2;
        this.rock3=rock3;
    }

    public ImageView award1() {
        return getGift1();

    }

    public ImageView award2() {
        return getGift2();
    }

    public ImageView award3() {
        return getGift3();
    }


    public void moveAwardLeft(ImageView gift1,ImageView gift2,ImageView gift3) {
        gift1.setX(gift1.getX() + 5.5);
        gift2.setX(gift2.getX() + 5.5);
        gift3.setX(gift3.getX() + 5.5);
    }

    public void moveAwardRight(ImageView gift1,ImageView gift2,ImageView gift3) {
        gift1.setX(gift1.getX() - 5.5);
        gift2.setX(gift2.getX() - 5.5);
        gift3.setX(gift3.getX() - 5.5);
    }

    private ImageView getGift1() {
        ImageView gift = new ImageView("E:\\Program Files (x86)\\CODING\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\Tool Character\\scratch-studio-760324.gif");
        gift.setX(rock1.getRock1().getX() + 100);
        gift.setY(rock1.getRock1().getY());
        gift.setFitHeight(rock1.getRock1().getFitHeight());
        gift.setFitWidth(rock1.getRock1().getFitWidth());
        //pane.getChildren().add(gift);
        return gift;
    }

    private ImageView getGift2() {
        ImageView gift1 = new ImageView("E:\\Program Files (x86)\\CODING\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\Tool Character\\scratch-studio-760324.gif");
        gift1.setX(rock2.getRock2().getX() + 100);
        gift1.setY(rock2.getRock2().getY());
        gift1.setFitHeight(rock2.getRock2().getFitHeight());
        gift1.setFitWidth(rock2.getRock2().getFitWidth());
        //pane.getChildren().add(gift1);
        return gift1;
    }

    private ImageView getGift3() {
        ImageView gift2 = new ImageView("E:\\Program Files (x86)\\CODING\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\Tool Character\\scratch-studio-760324.gif");
        gift2.setX(rock3.getRock3().getX() + 100);
        gift2.setY(rock3.getRock3().getY());
        gift2.setFitHeight(rock3.getRock3().getFitHeight());
        gift2.setFitWidth(rock3.getRock3().getFitWidth());
        //pane.getChildren().add(gift2);
        return gift2;
    }
}
