package org.incedo;

import org.junit.Test;
import static org.junit.Assert.*;

public class CargoTest {

    @Test
    public void testSetAndGetName() {
        Cargo cargo = new Cargo();
        cargo.setName("Electronics");

        assertEquals("Electronics", cargo.getName());
    }

    @Test
    public void testSetAndGetDescription() {
        Cargo cargo = new Cargo();
        cargo.setDescription("Fragile items");

        assertEquals("Fragile items", cargo.getDescription());
    }

    @Test
    public void testSetAndGetLength() {
        Cargo cargo = new Cargo();
        cargo.setLength(10.5);

        assertEquals(10.5, cargo.getLength(), 0.001);
    }

    @Test
    public void testSetAndGetWidth() {
        Cargo cargo = new Cargo();
        cargo.setWidth(5.2);

        assertEquals(5.2, cargo.getWidth(), 0.001);
    }

    @Test
    public void testCargoObjectNotNull() {
        Cargo cargo = new Cargo();

        assertNotNull(cargo);
    }
}