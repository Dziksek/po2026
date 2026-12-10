package agh.po.symulatorgui;

import agh.po.symulator.Car;
import agh.po.symulator.Gearbox;
import agh.po.symulator.Engine;
import agh.po.symulator.Position;
import agh.po.symulator.Clutch;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;

public class SamochodController {
    public TextField modelTextField;
    public TextField registrationTextField;
    public TextField weightTextField;
    public TextField speedTextField;
    public Button startButton;
    public Button stopButton;
    public TextField gearboxNameTextField;
    public TextField gearboxPriceTextField;
    public TextField gearboxWeightTextField;
    public TextField gearTextField;
    public Button gearupButton;
    public Button geardownButton;
    public TextField engineNameTextField;
    public TextField enginePriceTextField;
    public TextField engineWeightTextField;
    public TextField rpmTextField;
    public Button speedupButton;
    public Button speeddownButton;
    public TextField clutchNameTextField;
    public TextField clutchPriceTextField;
    public TextField clutchWeightTextField;
    public TextField clutchTextField;
    public Button pressButton;
    public Button releaseButton;
    public ComboBox carComboBox;
    public Button addCarButton;
    public Button removeCarButton;
    public ImageView carImageView;




    private Clutch clutch = new Clutch();
    private Engine engine = new Engine(8000, 800);
    private Gearbox gearbox = new Gearbox(5,clutch);
    private Position position = new Position(10,50);
    private Car car = new Car("KR12345", "BMW", 250,engine, gearbox, position);

    @FXML
    private void  onStartButton() {
        car.turnON();
    }
    @FXML
    private void onStopButton() {
        car.turnOFF();
    }
    @FXML
    private void onGearup() throws Exception {
        car.gearUp();
    }
    @FXML
    private void onGeardown() throws Exception {
        car.gearDown();
    }
    @FXML
    private void onSpeedUp() {
        car.speedUp();
    }
    @FXML
    private void onSpeedDown() {
        car.speedDown();
    }
    @FXML
    private void onPress() {
        car.Press();
    }
    @FXML
    private void onRelease() {
        car.Release();
    }
    private void refresh() {
        clutchTextField.setText(String.valueOf(car.clutchState()));


    }


    }
