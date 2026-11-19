package agh.po.symulator;

public class Engine extends Component {
    int maxengspeed;
    int engspeed;
    int defaultengspeed;

    public Engine(int maxengspeed, int defaultengspeed) {
        this.maxengspeed = maxengspeed;
        this.defaultengspeed = defaultengspeed;
    }

    public void start() {
        engspeed = defaultengspeed;
    }

    public void stop() {
        engspeed = 0;
    }

    public void speedup(int value) {
        engspeed = Math.min(engspeed + value, maxengspeed);
    }

    public void speeddown(int value) {
        engspeed = Math.max(engspeed - value, 0);
    }

    public int getEngspeed() {
        return engspeed;
    }
}