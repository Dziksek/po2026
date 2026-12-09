package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.*;

public class EngineTest {

    @Test
    public void testStart() {
        Engine engine = new Engine(5000, 800);

        engine.start();

        assertEquals(800, engine.getEngspeed());
    }

    @Test
    public void testSpeedup() {
        Engine engine = new Engine(5000, 800);

        engine.start();

        for (int i = 0; i < 50; i++) {
            engine.speedup();
        }

        assertEquals(5000, engine.getEngspeed());
    }

    @Test
    public void testStop() {
        Engine engine = new Engine(5000, 800);

        engine.start();
        engine.stop();

        assertEquals(0, engine.getEngspeed());
    }
}