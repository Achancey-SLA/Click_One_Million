import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.io.FileInputStream;
import java.time.LocalDate;
import java.util.Random;

import static java.lang.Boolean.FALSE;

public class Main extends Application {

    Random random = new Random();
    long clickedNum = 0;
    int clickStrength = 1;
    int clickMult = 1;
    ColorPicker colorPicker = new ColorPicker();
    Color colorValue = colorPicker.getValue();
    VBox vbox;
    Background bg;
    BackgroundFill bgColor;
    boolean dateDoubled = false;
    @Override
    public void start(Stage primaryStage) throws Exception {
        System.out.println(Font.getFontNames());
        Slider slider = new Slider(50, 400, 150);
        DatePicker datePicker = new DatePicker();
        Label datePickerLabel = new Label("Pick Adam's birthday for a surprise!");
        //button
        bgColor = new BackgroundFill(Color.WHITE, CornerRadii.EMPTY, Insets.EMPTY);
        bg = new Background (bgColor);
        Button button = new Button("Click por favor");
        Button rename = new Button("Rename");
        RadioButton doubleCheck = new RadioButton("Double power of clicks (cost: 50,000)");
        FileInputStream adamFile = new FileInputStream("Click_film.jpg");
        Image adamImage = new Image(adamFile);
        ImageView adamView = new ImageView(adamImage);
        adamView.setFitHeight(150);
        adamView.setFitWidth(150);


        ChoiceBox soupChoice = new ChoiceBox();
        soupChoice.getItems().add("Egg Soup");
        soupChoice.getItems().add("Tomato Soup");
        soupChoice.getItems().add("Chicken Noodle Soup");


        button.setFont(new Font("Arial",24));
        primaryStage.setTitle("Click One Million");
        TextField textField = new TextField();



        ProgressBar clickProgress = new ProgressBar(0);
        Label blank1 = new Label("      ");
        Label fontLabel = new Label("Button Font");
        Label label = new Label("Clicked: "+clickedNum );
        Label nameLabel = new Label("Name your button" );
        Label colorLabel = new Label("Background Color" );
        Label adamLabel = new Label("Adam Sandler" );
        Label soupLabel = new Label("Favorite Soup?");
        Label clickHim = new Label("Click Him To Strenghten Clicks");
        Label clickStrengthLabel = new Label("Current click strength: "+clickStrength);
        Label gambleLabel = new Label("Let's Go Gambling!");
        Label progressLabel = new Label("          Progress to 1 million:");
        Button adamButton = new Button("",adamView);


        label.setFont(new Font("Arial",24));
        blank1.setFont(new Font("Arial",24));
        fontLabel.setFont(new Font("Arial",24));
        progressLabel.setFont(new Font("Arial",24));
        gambleLabel.setFont(new Font("Arial",24));
        soupLabel.setFont(new Font("Comic Sans",24));
        nameLabel.setFont(new Font("Arial",24));
        adamLabel.setFont(new Font("Arial",24));
        clickHim.setFont(new Font("Arial",24));
        colorLabel.setFont(new Font("Arial",24));
        datePickerLabel.setFont(new Font("Arial",24));
        clickStrengthLabel.setFont(new Font("Arial",24));
        doubleCheck.setFont((new Font("Arial",24)));


        MenuItem menuItem1 = new MenuItem("gamble 1 point for 10");
        MenuItem menuItem2 = new MenuItem("gamble 10 points for 100");
        MenuItem menuItem3 = new MenuItem("gamble 100 points for 1000");
        MenuItem menuItem4 = new MenuItem("gamble 1000 points for 10000");

        ComboBox comboBox = new ComboBox();
        comboBox.setEditable(true);

        comboBox.getItems().add("Arial");
        comboBox.getItems().add("Chalkboard");
        comboBox.getItems().add("American Typewriter");

        slider.setOnMouseReleased(event -> {
            adamView.setFitWidth(slider.getValue());
        });

        menuItem1.setOnAction(event -> {
            System.out.println("Option 1 selected via Lambda");

            if(clickedNum>0){
                clickedNum-=1;
                gambleLabel.setText("try again");
                if(random.nextInt(6)>4){
                    clickedNum+=10;
                    gambleLabel.setText("you won 10!");
                }
                label.setText(("Clicked: "+clickedNum ));
                clickProgress.setProgress((double) clickedNum/1000000);

            }

        });



        menuItem2.setOnAction(event -> {
            if(clickedNum>9){
                clickedNum-=10;
                gambleLabel.setText("try again");
                if(random.nextInt(6)>4){
                    clickedNum+=100;
                    gambleLabel.setText("you won 100!");
                }
                label.setText(("Clicked: "+clickedNum ));
                clickProgress.setProgress((double) clickedNum/1000000);
            }
        });

        menuItem3.setOnAction(event -> {
            if(clickedNum>99){
                clickedNum-=100;
                gambleLabel.setText("try again");
                if(random.nextInt(6)>4){
                    clickedNum+=1000;
                    gambleLabel.setText("you won 1000!");
                }
                label.setText(("Clicked: "+clickedNum ));
                clickProgress.setProgress((double) clickedNum/1000000);
            }
        });

        menuItem4.setOnAction(event -> {
            if(clickedNum>999){
                clickedNum-=1000;
                gambleLabel.setText("try again");
                if(random.nextInt(6)>4){
                    clickedNum+=10000;
                    gambleLabel.setText("you won 10000!");
                }
                label.setText(("Clicked: "+clickedNum ));
                clickProgress.setProgress((double) clickedNum/1000000);
            }
        });

        colorPicker.setOnAction(event -> {
            bgColor = new BackgroundFill(colorPicker.getValue(),CornerRadii.EMPTY, Insets.EMPTY);
            bg = new Background(bgColor);
            vbox.setBackground(bg);
        });

        datePicker.setOnAction(event -> {
            if(!dateDoubled && (datePicker.getValue().equals(LocalDate.of(1966,9,9)))){
                dateDoubled = true;
                datePickerLabel.setText("Total clicks have been doubled!!");
                clickedNum*=2;
                label.setText(("Clicked: "+clickedNum ));
                clickProgress.setProgress((double) clickedNum/1000000);
            }
        });

        comboBox.setOnAction(event -> {
            button.setFont(new Font(comboBox.getValue().toString(),24));
        });



        MenuButton menuButton = new MenuButton("Gambling", null, menuItem1, menuItem2, menuItem3,menuItem4);

        HBox buttonBox = new HBox(button, label, progressLabel,clickProgress);
        HBox otherBox = new HBox(textField,rename,nameLabel,blank1, comboBox,fontLabel);
        VBox adamInfo = new VBox(adamLabel,clickHim,clickStrengthLabel);
        HBox row3 = new HBox(adamButton,adamInfo);
        HBox row4 = new HBox(soupChoice,soupLabel);
        HBox row5 = new HBox(menuButton, gambleLabel);
        HBox row6 = new HBox(doubleCheck);
        HBox row7 = new HBox(colorPicker,colorLabel);
        HBox row8 = new HBox(datePicker,datePickerLabel);
        vbox = new VBox(20, buttonBox, otherBox,row3,slider,row4,row5,row6,row7,row8);
        Scene scene = new Scene(vbox, 800, 800);

        button.setOnAction(actionEvent ->  {
            clickedNum+=clickStrength*clickMult;
            label.setText(("Clicked: "+clickedNum ));
            clickProgress.setProgress((double) clickedNum/1000000);
            if(clickedNum>=1000000){
                progressLabel.setText("You Clicked One Million!!");
            }
        });

        doubleCheck.setOnAction(actionEvent ->  {
            if(doubleCheck.isSelected()) {
                if (clickedNum < 50000) {
                    doubleCheck.setSelected(false);
                }
                else {
                    clickedNum -= 50000;
                    clickMult = 2;
                    doubleCheck.setText("clicks doubled");
                    label.setText(("Clicked: "+clickedNum ));
                    clickProgress.setProgress((double) clickedNum/1000000);
                }
            }
            else{
                doubleCheck.setSelected(true);
            }
        });

        adamButton.setOnAction(actionEvent ->  {
            clickStrength+=1;
            clickStrengthLabel.setText(("current click strength: "+clickStrength));

        });

        rename.setOnAction(actionEvent ->  {
            button.setText(textField.getText());
        });
        vbox.setBackground(bg);
        primaryStage.setScene(scene);
        primaryStage.show();
    }


    public static void main(String[] args) {
        Application.launch(args);
    }

}