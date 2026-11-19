package agh.po.symulator;

public class Clutch extends Component {
    boolean clutchstate;

    public void press() {
        clutchstate = true;
    }

    public void release() {
        clutchstate = false;
    }

    public boolean isPressed() {
        return clutchstate;
    }
}