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

    public void speedup() {
        if (engspeed > 0) {
            engspeed = Math.min(engspeed + 100, maxengspeed);
        }
    }

    public void speeddown() {
        if (engspeed > 0) {
            engspeed = Math.max(engspeed - 100, defaultengspeed);
        }
    }

    public int getEngspeed() {
        return engspeed;
    }
}