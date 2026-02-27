package POC_2;

import java.util.Scanner;

class Shipment {
    private int id;
    private String shipperName;
    private String modeOfTransportation;
    private Float totalWeight;
    private String arrivalPort;
    private String departurePort;

    private static int nextShipmentId = 1000;

    public Shipment(int id, String shipperName, String modeOfTransportation, Float totalWeight, String arrivalPort,
            String departurePort) {
        this.id = id;
        this.shipperName = shipperName;
        this.modeOfTransportation = modeOfTransportation;
        this.totalWeight = totalWeight;
        this.arrivalPort = arrivalPort;
        this.departurePort = departurePort;
    }

    public static Shipment createNewShipment(String shipperName, String modeOfTransportation, Float totalWeight,
            String arrivalPort, String departurePort) {
        return new Shipment(nextShipmentId++, shipperName, modeOfTransportation, totalWeight, arrivalPort,
                departurePort);
    }

    @Override
    public String toString() {
        return String.format("%-15d%-15s%-25s%-15s%-20s%s", this.id, this.shipperName, this.modeOfTransportation,
                this.totalWeight.toString() + "Kg", this.arrivalPort, this.departurePort);
    }

}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number of shipments:");
        int numberOfShipments = scanner.nextInt();
        scanner.nextLine(); // Consume the newline character

        Shipment[] shipments = new Shipment[numberOfShipments];
        for (int i = 0; i < numberOfShipments; i++) {
            System.out.println("Enter details for shipment " + (i + 1) + ":");
            System.out.print("Shipper Name: ");
            String shipperName = scanner.nextLine();
            System.out.print("Mode of Transportation: ");
            String modeOfTransportation = scanner.nextLine();
            System.out.print("Total Weight (in Kg): ");
            Float totalWeight = scanner.nextFloat();
            scanner.nextLine(); // Consume the newline character
            System.out.print("Arrival Port: ");
            String arrivalPort = scanner.nextLine();
            System.out.print("Departure Port: ");
            String departurePort = scanner.nextLine();

            shipments[i] = Shipment.createNewShipment(shipperName, modeOfTransportation, totalWeight, arrivalPort,
                    departurePort);
        }

        System.out.println("\nShipment Details are :");
        System.out.println(
                String.format("%-15s%-15s%-25s%-15s%-20s%s", "Shipment ID", "Shipper Name", "Mode of Transportation",
                        "Total Weight", "Arrival Port", "Departure Port"));

        for (Shipment shipment : shipments) {
            System.out.println(shipment.toString());
        }

    }
}
