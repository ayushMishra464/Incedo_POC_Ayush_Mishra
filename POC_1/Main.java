import java.util.Scanner;

class Cargo {
    private String name;
    private String description;
    private double width;
    private double length;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public void displayCargoDetails() {
        System.out.println("Cargo Name: " + name);
        System.out.println("Description: " + description);
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
    }
}

public class Main {
    public static void main(String[] args) {
        Cargo cargo1 = new Cargo();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the cargo details:");
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Description: ");
        String description = scanner.nextLine();
        System.out.print("Length: ");
        double length = scanner.nextDouble();
        System.out.print("Width: ");
        double width = scanner.nextDouble();
        scanner.close();

        System.out.println("\nCargo details are:");

        cargo1.setName(name);
        cargo1.setDescription(description);
        cargo1.setLength(length);
        cargo1.setWidth(width);

        cargo1.displayCargoDetails();
    }
}
