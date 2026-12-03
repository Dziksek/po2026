package agh.po.symulator;

public class Main {
    public static void main(String[] args) throws Exception {

        Engine engine = new Engine(5000, 800);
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

        engine.speedup();

        Position target = new Position(3, 4);

        while (position.x != target.x || position.y != target.y) {
            position.move(0.1, 10, target);
            System.out.println(position.getPozycja());
        }

        car.showState();

        car.turnOFF();

        System.out.println("----------------");

        car.showState();
    }
}