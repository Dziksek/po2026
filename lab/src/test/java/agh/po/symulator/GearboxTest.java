package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.*;

public class GearboxTest {

    @Test
    public void testChangeGear() throws Exception {
        Clutch clutch = new Clutch();
        Gearbox gearbox = new Gearbox(6, clutch);

        clutch.press();

        gearbox.gearup();
        assertEquals(1, gearbox.getCurrentgear());

        gearbox.geardown();
        assertEquals(0, gearbox.getCurrentgear());
    }

    @Test
    public void testGearLimits() throws Exception {
        Clutch clutch = new Clutch();
        Gearbox gearbox = new Gearbox(6, clutch);

        clutch.press();

        for (int i = 0; i < 10; i++) {
            gearbox.gearup();
        }

        assertEquals(6, gearbox.getCurrentgear());

        for (int i = 0; i < 10; i++) {
            gearbox.geardown();
        }

        assertEquals(0, gearbox.getCurrentgear());
    }

    @Test(expected = Exception.class)
    public void testGearupWithoutClutch() throws Exception {
        Clutch clutch = new Clutch();
        Gearbox gearbox = new Gearbox(6, clutch);

        clutch.release();
        gearbox.gearup();
    }

    @Test(expected = Exception.class)
    public void testGeardownWithoutClutch() throws Exception {
        Clutch clutch = new Clutch();
        Gearbox gearbox = new Gearbox(6, clutch);

        clutch.release();
        gearbox.geardown();
    }
}