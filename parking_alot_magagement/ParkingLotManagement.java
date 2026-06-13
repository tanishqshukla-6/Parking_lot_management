import java.util.ArrayList;
import java.util.Scanner;

// Vehicle Class
class Vehicle {
    private String vehicleNumber;
    private String ownerName;
    private String vehicleType;

    public Vehicle(String vehicleNumber, String ownerName, String vehicleType) {
        this.vehicleNumber = vehicleNumber;
        this.ownerName = ownerName;
        this.vehicleType = vehicleType;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    @Override
    public String toString() {
        return "Vehicle No: " + vehicleNumber +
                ", Owner: " + ownerName +
                ", Type: " + vehicleType;
    }
}

// ParkingLot Class
class ParkingLot {
    private ArrayList<Vehicle> parkedVehicles = new ArrayList<>();
    private int capacity;

    public ParkingLot(int capacity) {
        this.capacity = capacity;
    }

    // Park Vehicle
    public void parkVehicle(Vehicle vehicle) {
        if (parkedVehicles.size() < capacity) {
            parkedVehicles.add(vehicle);
            System.out.println("Vehicle Parked Successfully!");
        } else {
            System.out.println("Parking Lot Full!");
        }
    }

    // Remove Vehicle
    public void removeVehicle(String vehicleNumber) {
        boolean found = false;

        for (Vehicle v : parkedVehicles) {
            if (v.getVehicleNumber().equalsIgnoreCase(vehicleNumber)) {
                parkedVehicles.remove(v);
                System.out.println("Vehicle Removed Successfully!");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Vehicle Not Found!");
        }
    }

    // Display Vehicles
    public void displayVehicles() {
        if (parkedVehicles.isEmpty()) {
            System.out.println("No Vehicles Parked.");
        } else {
            System.out.println("\n--- Parked Vehicles ---");
            for (Vehicle v : parkedVehicles) {
                System.out.println(v);
            }
        }
    }

    // Available Slots
    public void availableSlots() {
        System.out.println("Available Slots: " + (capacity - parkedVehicles.size()));
    }
}

// Main Class
public class ParkingLotManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Parking Capacity: ");
        int capacity = sc.nextInt();
        sc.nextLine();

        ParkingLot parkingLot = new ParkingLot(capacity);

        int choice;

        do {
            System.out.println("\n===== Parking Lot Management =====");
            System.out.println("1. Park Vehicle");
            System.out.println("2. Remove Vehicle");
            System.out.println("3. Display Parked Vehicles");
            System.out.println("4. Check Available Slots");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Vehicle Number: ");
                    String number = sc.nextLine();

                    System.out.print("Enter Owner Name: ");
                    String owner = sc.nextLine();

                    System.out.print("Enter Vehicle Type (Car/Bike): ");
                    String type = sc.nextLine();

                    Vehicle vehicle = new Vehicle(number, owner, type);
                    parkingLot.parkVehicle(vehicle);
                    break;

                case 2:
                    System.out.print("Enter Vehicle Number to Remove: ");
                    String removeNumber = sc.nextLine();

                    parkingLot.removeVehicle(removeNumber);
                    break;

                case 3:
                    parkingLot.displayVehicles();
                    break;

                case 4:
                    parkingLot.availableSlots();
                    break;

                case 5:
                    System.out.println("Exiting Program...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}