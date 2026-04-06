import java.util.ArrayList;
import java.util.List;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        List<String> trainConsist = new ArrayList<>();

        System.out.println("Train consist initialized successfully.");
        System.out.println("Total number of bogies: " + trainConsist.size());

        System.out.println("Application ready for further operations...");
    }
}
// ===== UC2: Add Passenger Bogies =====
System.out.println("\n--- UC2: Add Passenger Bogies ---");

List<String> passengerBogies = new ArrayList<>();

passengerBogies.add("Sleeper");
passengerBogies.add("AC Chair");
passengerBogies.add("First Class");

System.out.println("Passenger Bogies: " + passengerBogies);

passengerBogies.remove("AC Chair");
System.out.println("After removing AC Chair: " + passengerBogies);

boolean exists = passengerBogies.contains("Sleeper");
System.out.println("Is Sleeper present? " + exists);

System.out.println("Final Passenger Bogies: " + passengerBogies);