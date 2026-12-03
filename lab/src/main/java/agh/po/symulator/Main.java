package agh.po.symulator;

public class Main {
    public static void main(String[] args) {

        Engine engine = new Engine(7000, 800);
        Clutch clutch = new Clutch();
        Gearbox gearbox = new Gearbox(6, clutch);
        Position position = new Position();

        Car car = new Car("KR12345", "BMW", 250,
                engine, gearbox, position);

        car.turnON();

        clutch.press();
        gearbox.gearup();
        gearbox.gearup();
        gearbox.geardown();
        clutch.release();

        engine.speedup(1000);

        Position target = new Position(15, 50);

        car.position.move(1, 10, target);

        car.showState();

        car.turnOFF();

        System.out.println("----------------");

        car.showState();
    }
}