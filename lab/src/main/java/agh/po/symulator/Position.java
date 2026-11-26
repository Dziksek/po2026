package agh.po.symulator;

public class Position {
    double x;
    double y;

    public void updatePosition(double deltaX, double deltaY) {
        x = x + deltaX;
        y = y + deltaY;
    }

    public String getPozycja() {
        return  "Position = (" +  x + " , " + y + ")";
    }

    public void move(double destx, double desty) {
        double odleglosc = Math.sqrt(Math.pow(destx - x, 2) +  Math.pow(desty - y, 2));

        double a = (desty - y)/(destx - x);
        double b = (y - a*x);


        if (desty > y){
            for(double i = 0;(i + y) <= desty;i++) {
                i = i/10;
                y = y + i;
                x = (y-b)/a;

            }
        }
        else if (desty < y) {
            for(double i = 0;y >= i + desty;i++) {
                i = i/10;
                y = y + i;
                x = (y-b)/a;

            }
        }

    }


}
