package agh.po.symulator;

public class Position {
    double x;
    double y;

    public Position() {
        x = 0;
        y = 0;
    }

    public Position(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void updatePosition(double deltaX, double deltaY) {
        x = x + deltaX;
        y = y + deltaY;
    }

    public String getPozycja() {
        return "Position = (" + x + " , " + y + ")";
    }

    public boolean move(double dt, double v, Position target) {
        double distance = Math.sqrt(
                Math.pow(target.x - x, 2) +
                        Math.pow(target.y - y, 2)
        );

        double step = v * dt;

        if (distance <= step) {
            x = target.x;
            y = target.y;
            return true;
        }

        double dx = step * (target.x - x) / distance;
        double dy = step * (target.y - y) / distance;

        updatePosition(dx, dy);

        return false;
    }
}