package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.*;

public class Position_test {

    @Test
    public void testMove() {
        Position position = new Position(0, 0);
        Position target = new Position(3, 4);

        position.move(0.1, 10, target);

        assertEquals(0.6, position.x, 0.001);
        assertEquals(0.8, position.y, 0.001);
    }

    @Test
    public void testReachTarget() {
        Position position = new Position(0, 0);
        Position target = new Position(3, 4);

        position.move(1, 5, target);

        assertEquals(3.0, position.x, 0.001);
        assertEquals(4.0, position.y, 0.001);
    }

    @Test
    public void testOvershoot() {
        Position position = new Position(0, 0);
        Position target = new Position(3, 4);

        position.move(1, 10, target);

        assertEquals(3.0, position.x, 0.001);
        assertEquals(4.0, position.y, 0.001);
    }

    @Test
    public void testAlreadyAtTarget() {
        Position position = new Position(3, 4);
        Position target = new Position(3, 4);

        position.move(0.1, 10, target);

        assertEquals(3.0, position.x, 0.001);
        assertEquals(4.0, position.y, 0.001);
    }
}