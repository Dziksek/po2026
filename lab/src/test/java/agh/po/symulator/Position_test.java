package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.*;

public class Position_test {

    @Test
    public void testMove() {
        Position position = new Position(0, 0);
        Position target = new Position(10, 0);

        position.move(1, 2, target);

        assertEquals(2.0, position.x, 0.001);
        assertEquals(0.0, position.y, 0.001);
    }
}