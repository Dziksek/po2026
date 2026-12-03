package agh.po.symulator;

public class Gearbox extends Component {
    int currentgear;
    int gearcount;

    Clutch clutch;

    public Gearbox(int gearcount, Clutch clutch) {
        this.gearcount = gearcount;
        this.clutch = clutch;
        this.currentgear = 0;
    }

    public void gearup() throws Exception {
        if (clutch.isPressed() && currentgear < gearcount) {
            currentgear = currentgear + 1;
        } else if (!clutch.isPressed()) {
            throw new Exception("Clutch is not pressed!");
        }
    }

    public void geardown() throws Exception {
        if (clutch.isPressed() && currentgear > 0) {
            currentgear = currentgear - 1;
        } else if (!clutch.isPressed()) {
            throw new Exception("Clutch is not pressed!");
        }
    }

    public void resetGear() {
        currentgear = 0;
    }

    public int getCurrentgear() {
        return currentgear;
    }
}