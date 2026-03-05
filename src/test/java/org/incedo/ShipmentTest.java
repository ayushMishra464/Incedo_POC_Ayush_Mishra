package org.incedo;

import org.junit.Test;
import static org.junit.Assert.*;

public class ShipmentTest{
    @Test
    public void testCreateNewShipment() {
        Shipment shipment1 = Shipment.createNewShipment(
                "Ayush", "Air", 100.0f, "Mumbai", "Delhi");

        assertNotNull(shipment1);

    }
   // created this method separately so that each function has only one work to do. promoting First SOLID Principal.
    @Test
    public void testCorrectObjectCreation(){
        Shipment shipment1 = Shipment.createNewShipment(
                "Ayush", "Air", 100.0f, "Mumbai", "Delhi");
        Shipment shipment2 = new Shipment( 1001, "Ayush", "Air", 100.0f, "Mumbai", "Delhi");

        assertEquals(shipment2.toString(),shipment1.toString());
    }

    @Test
    public void testShipmentId(){
        Shipment shipment1 = Shipment.createNewShipment(
                "Anil", "Air", 100.0f, "Mumbai", "Delhi");

        assertEquals(1002,shipment1.getId());
    }
}

