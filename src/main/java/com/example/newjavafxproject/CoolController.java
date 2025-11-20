package com.example.newjavafxproject;

import javafx.fxml.FXML;
import javafx.geometry.Point3D;
import javafx.scene.AmbientLight;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;

import static java.lang.Math.PI;

public class CoolController {

    public RadioButton radio2;
    public RadioButton radio3;
    public RadioButton radio4;
    public RadioButton radio5;
    public Slider slider1;
    public Slider slider2;
    public Slider slider3;
    public Slider slider4;
    public Slider imageSlider;
    public ImageView squareImage;
    public ImageView squareImage2;
    public AmbientLight colorLight;
    public ColorPicker lightColorPicker;
    public VBox selectorBox;
    int imageVX;
    int imageVY;
    int imageVX2;
    float imageVY2;

    @FXML
    private Label welcomeText;
    public Box coolBox;
    PhongMaterial catMaterial;

    Image catImage1;


    ArrayList<RadioButton> catButtons;

    ArrayList<Image> catImages;
    int currentSelected;


    @FXML
    public void initialize()throws IOException {
        catImages = new ArrayList<Image>();
        imageVX=1;
        imageVY=1;
        imageVX2=2;
        currentSelected = 1;
        catButtons = new ArrayList<RadioButton>();
        addImage(new FileInputStream("src/cat1.jpg"),"Sam");
        addImage(new FileInputStream("src/cat2.jpg"),"Old Dueteronomy");
        addImage(new FileInputStream("src/cat3.jpg"),"Fluffy Boy");
        addImage(new FileInputStream("src/cat4.jpg"),"Ms. Intelligence");
        addImage(new FileInputStream("src/cat5.png"),"Cheshire");
        addImage(new FileInputStream("src/cat6.png"),"Cit Cat");
        addImage(new FileInputStream("src/cat7.png"),"Cat-illac");
        addImage(new FileInputStream("src/cat8.png"),"Cat-aclysm");
        addImage(new FileInputStream("src/cat9.png"),"Cat-astrophe");
        addImage(new FileInputStream("src/cat10.jpg"),"Cat-tle");
        addImage(new FileInputStream("src/cat11.png"),"Cat-erpillar");
        addImage(new FileInputStream("src/cat12.png"),"Ghost");

        System.out.println(selectorBox.getChildren().getLast());


        catMaterial = new PhongMaterial();

        updateImage();

        slider1.setValue(50);
        slider2.setValue(50);
        slider3.setValue(50);
        slider4.setValue(50);
        coolBox.setRotationAxis(new Point3D((slider1.getValue()*2)-1,(slider2.getValue()*2)-1,(slider3.getValue()*2)-1));
        coolBox.setRotate(slider4.getValue()*3.6);
    }



    public void catBoxSelected(){
        catButtons.get(currentSelected).setSelected(false);
        for(RadioButton eachButton: catButtons){


            if(eachButton.isSelected()){
                currentSelected = catButtons.indexOf(eachButton);
            }
        }
        updateImage();
    }

    public void nextImage(){
        catButtons.get(currentSelected).setSelected(false);
        currentSelected=(currentSelected+1)%catImages.size();


        updateImage();

    }

    public void sliderImage(){
        catButtons.get(currentSelected).setSelected(false);
        currentSelected=(int)imageSlider.getValue()-1;

        updateImage();

    }

    public void changeLightColor(){
        colorLight.setColor(lightColorPicker.getValue());

    }

    public void changeCubeAxis(){
        coolBox.setRotationAxis(new Point3D((slider1.getValue()*2)-1,(slider2.getValue()*2)-1,(slider3.getValue()*2)-1));
        coolBox.setRotate(slider4.getValue()*3.6);
    }

    public void moveImage(){
        if(squareImage.getLayoutX()>=550){
            imageVX=-1;
        }
        if(squareImage.getLayoutX()<=400){
            imageVX=1;
        }
        if(squareImage.getLayoutY()>=350){
            imageVY=-1;
        }
        if(squareImage.getLayoutY()<=0){
            imageVY=1;
        }
        if(squareImage2.getLayoutX()>=550){
            imageVX2=-2;
        }
        if(squareImage2.getLayoutX()<=400){
            imageVX2=2;
        }
        if(squareImage2.getLayoutY()<=349){
            imageVY2+=0.2f;
        }
        if(squareImage2.getLayoutY()>=350){
            imageVY2=-10;
        }
        float bounceDistanceX = (float)(squareImage2.getLayoutX()-squareImage.getLayoutX());
        float bounceDistanceY = (float)(squareImage2.getLayoutY()-squareImage.getLayoutY());
        if((imageVY2>0)&&(bounceDistanceX<40)&&(bounceDistanceX>-40)&&(bounceDistanceY>-50)&&(bounceDistanceY<-35)){
            imageVY2=-10;
        }
        else{
        }
        squareImage.setLayoutX(squareImage.getLayoutX()+imageVX);
        squareImage.setLayoutY(squareImage.getLayoutY()+imageVY);
        squareImage2.setLayoutX(squareImage2.getLayoutX()+imageVX2);
        squareImage2.setLayoutY(squareImage2.getLayoutY()+imageVY2);

        coolBox.setRotate(coolBox.getRotate()+2);
        slider4.setValue((coolBox.getRotate()%360)/3.6);
    }

    void updateImage(){
        catMaterial.setDiffuseMap(catImages.get(currentSelected));
        squareImage.setImage(catImages.get(currentSelected));
        squareImage2.setImage(catImages.get(currentSelected));
        coolBox.setMaterial(catMaterial);
        imageSlider.setValue(currentSelected+1);
        catButtons.get(currentSelected).setSelected(true);
        imageSlider.setMax(catImages.size());
    }

    void addImage(FileInputStream file, String name){
        catImages.add(new Image(file));
        RadioButton catRadio = new RadioButton(name);
        selectorBox.getChildren().add(catRadio);
        catRadio.setOnAction(event -> {
            catBoxSelected();
        });
        catButtons.add(catRadio);

    }
}
