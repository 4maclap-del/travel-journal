import java.util.Scanner;

// Custom Exception for handling full journal
class JournalFullException extends Exception {
    public JournalFullException(String message) {
        super(message);
    }
}

// Custom Exception for handling trip not found
class TripNotFoundException extends Exception {
    public TripNotFoundException(String message) {
        super(message);
    }
}

// Trip class to represent a travel trip
class Trip {
    String destination;
    String date;
    String description;

    // Constructor to initialize a new trip
    public Trip(String destination, String date, String description) {
        this.destination = destination;
        this.date = date;
        this.description = description;
    }
}

// Main class to manage the travel journal
public class traveljournal {
    static Trip[] journal = new Trip[5]; // Array to store trips
    static int tripCount = 0; // Counter to keep track of trips

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Do not close this scanner

        int choice;
        do {
            System.out.println("\nPersonal Travel Journal");
            System.out.println("1. Add a Trip");
            System.out.println("2. View All Trips");
            System.out.println("3. Search for a Trip");
            System.out.println("4. Delete a Trip");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                switch (choice) {
                    case 1:
                        addTrip(scanner);
                        break;
                    case 2:
                        viewAllTrips();
                        break;
                    case 3:
                        searchTrip(scanner);
                        break;
                    case 4:
                        deleteTrip(scanner);
                        break;
                    case 5:
                        System.out.println("Exiting the system. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a valid number.");
                scanner.nextLine(); 
            }
        } while (true);
    }

    // Method to add a trip to the journal
    public static void addTrip(Scanner scanner) {
        try {
            if (tripCount >= journal.length) {
                throw new JournalFullException("Journal is full. Cannot add more trips.");
            }

            System.out.print("Enter Destination: ");
            String destination = scanner.nextLine();
            System.out.print("Enter Date (YYYY-MM-DD): ");
            String date = scanner.nextLine();
            System.out.print("Enter Description: ");
            String description = scanner.nextLine();

            journal[tripCount] = new Trip(destination, date, description);
            tripCount++;
            System.out.println("Trip added successfully!");
        } catch (JournalFullException e) {
            System.out.println(e.getMessage());
        }
    }

    // Method to view all trips in the journal
    public static void viewAllTrips() {
        if (tripCount == 0) {
            System.out.println("No trips recorded.");
        } else {
            System.out.println("\nYour Travel Journal:");
            for (int i = 0; i < tripCount; i++) {
                System.out.println((i + 1) + ". Destination: " + journal[i].destination +
                        ", Date: " + journal[i].date +
                        ", Description: " + journal[i].description);
            }
        }
    }

    // Method to search for a trip by destination
    public static void searchTrip(Scanner scanner) {
        System.out.print("Enter Destination to Search: ");
        String destination = scanner.nextLine();

        try {
            boolean found = false;
            for (int i = 0; i < tripCount; i++) {
                if (journal[i].destination.equalsIgnoreCase(destination)) {
                    System.out.println("Trip found: " +
                            "Destination: " + journal[i].destination +
                            ", Date: " + journal[i].date +
                            ", Description: " + journal[i].description);
                    found = true;
                    break;
                }
            }

            if (!found) {
                throw new TripNotFoundException("No trip found to " + destination + ".");
            }
        } catch (TripNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    // Method to delete a trip by destination
    public static void deleteTrip(Scanner scanner) {
        System.out.print("Enter Destination to Delete: ");
        String destination = scanner.nextLine();

        try {
            boolean found = false;
            for (int i = 0; i < tripCount; i++) {
                if (journal[i].destination.equalsIgnoreCase(destination)) {
                    for (int j = i; j < tripCount - 1; j++) {
                        journal[j] = journal[j + 1];
                    }
                    journal[tripCount - 1] = null;
                    tripCount--;
                    System.out.println("Trip to " + destination + " deleted successfully.");
                    found = true;
                    break;
                }
            }

            if (!found) {
                throw new TripNotFoundException("No trip found to " + destination + ".");
            }
        } catch (TripNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
