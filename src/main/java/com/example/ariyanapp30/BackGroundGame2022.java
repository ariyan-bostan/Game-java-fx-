package com.example.ariyanapp30;

import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class BackGroundGame2022 implements BackGroundGame {
    private ImageView imageView;
    private ImageView imageView1;
    private ImageView imageView2;
    private ImageView imageView3;
    private Pane pane;
    private int height;

    public BackGroundGame2022(Pane pane, int height) {
        this.pane = pane;
        this.height=height;
    }

    public  void backGround1() {
         imageView1 = backGround(0);
    }
    public  ImageView backGround2() {
         imageView2 = backGround(3000);
        return imageView2;
    }



    public  void backGround3() {
         imageView3 = backGround( 6000);
//        return imageView3;
    }

    public  void moveBackGroundRight() {
        imageView1.setX(imageView1.getX() - 5.5);
        imageView2.setX(imageView2.getX() - 5.5);
        imageView3.setX(imageView3.getX() - 5.5);
    }

    public  void moveBackGroundLeft() {
        imageView1.setX(imageView1.getX() + 5.5);
        imageView2.setX(imageView2.getX() + 5.5);
        imageView3.setX(imageView3.getX() + 5.5);
    }
    private ImageView backGround( int i) {
        imageView = new ImageView("E:\\Program Files (x86)\\CODING\\Project Java\\ariyanApp30\\src\\main\\resources\\com\\example\\ariyanapp30\\BackGround\\vectorstock_7926680.jpg");
        imageView.setX(i);
        imageView.setY(30);
        imageView.setFitHeight(height);
        pane.getChildren().add(imageView);
        return imageView;
    }
    @Override
    public ImageView getImageView1() {
        return imageView1;
    }

    @Override
    public ImageView getImageView2() {
        return imageView2;
    }

    @Override
    public ImageView getImageView3() {
        return imageView3;
    }
}
