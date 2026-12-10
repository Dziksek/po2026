package agh.po.symulator;

public class Car {
    boolean onstate;
    String carid;
    String carmodel;
    int vmax;

    Clutch clutch;

    Engine engine;
    Gearbox gearbox;
    Position position;

    public Car(String carid, String carmodel, int vmax,
               Engine engine, Gearbox gearbox, Position position) {
        this.carid = carid;
        this.carmodel = carmodel;
        this.vmax = vmax;
        this.engine = engine;
        this.gearbox = gearbox;
        this.position = position;
    }

    public void turnON() {
        engine.start();
        onstate = true;
    }

    public void turnOFF() {
        engine.stop();
        gearbox.resetGear();
        onstate = false;
    }

    public void showState() {
        System.out.println("Model: " + carmodel);
        System.out.println("Registration: " + carid);
        System.out.println("Engine on: " + onstate);
        System.out.println("RPM: " + engine.getEngspeed());
        System.out.println("Gear: " + gearbox.getCurrentgear());
        System.out.println("Clutch: " + gearbox.clutch.isPressed());
        System.out.println(position.getPozycja());
    }
    public void gearUp() throws Exception {
        gearbox.gearup();
    }
    public void gearDown() throws Exception {
        gearbox.geardown();
    }
    public void speedUp() {
        engine.speedup();
    }
    public void speedDown() {
        engine.speeddown();
    }
    public void Press() {
        clutch.press();
    }
    public void Release() {
        clutch.release();
    }
    public boolean clutchState() {
        return clutch.clutchstate;
    }


}