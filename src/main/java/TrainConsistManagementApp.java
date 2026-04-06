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

// ===== UC3: Track Unique Bogie IDs =====
System.out.println("\n--- UC3: Unique Bogie ID Tracking ---");

Set<String> bogieIds = new HashSet<>();

bogieIds.add("BG101");
bogieIds.add("BG102");
bogieIds.add("BG103");
bogieIds.add("BG101");
bogieIds.add("BG102");

System.out.println("Unique Bogie IDs: " + bogieIds);

// ===== UC4: Maintain Ordered Train Consist (LinkedList) =====
System.out.println("\n--- UC4: Ordered Train Consist ---");

LinkedList<String> train = new LinkedList<>();

train.add("Engine");
train.add("Sleeper");
train.add("AC");
train.add("Cargo");
train.add("Guard");

train.add(2, "Pantry");

train.removeFirst();
train.removeLast();

System.out.println("Final Train Consist: " + train);

// ===== UC5: Preserve Insertion Order using LinkedHashSet =====
System.out.println("\n--- UC5: Train Formation (LinkedHashSet) ---");

Set<String> formation = new LinkedHashSet<>();

formation.add("Engine");
formation.add("Sleeper");
formation.add("Cargo");
formation.add("Guard");

formation.add("Sleeper"); // duplicate (ignored automatically)

System.out.println("Final Train Formation: " + formation);

// ===== UC6: Map Bogie to Capacity (HashMap) =====
System.out.println("\n--- UC6: Bogie Capacity Mapping ---");

Map<String, Integer> bogieCapacity = new HashMap<>();

bogieCapacity.put("Sleeper", 72);
bogieCapacity.put("AC Chair", 78);
bogieCapacity.put("First Class", 24);

for (Map.Entry<String, Integer> entry : bogieCapacity.entrySet()) {
        System.out.println(entry.getKey() + " -> Capacity: " + entry.getValue());
        }

// ===== UC7: Sort Bogies by Capacity (Comparator) =====
        System.out.println("\n--- UC7: Sort Bogies by Capacity ---");

List<Bogie> bogieList = new ArrayList<>();

bogieList.add(new Bogie("Sleeper", 72));
        bogieList.add(new Bogie("AC Chair", 56));
        bogieList.add(new Bogie("First Class", 24));

        bogieList.sort(Comparator.comparingInt(b -> b.capacity));

        for (Bogie b : bogieList) {
        System.out.println(b.name + " -> Capacity: " + b.capacity);
}

        // ===== UC8: Filter Passenger Bogies using Streams =====
System.out.println("\n--- UC8: Filter Bogies (Capacity > 60) ---");

List<Bogie> filteredBogies = bogieList.stream()
        .filter(b -> b.capacity > 60)
        .toList();   // use collect(...) if older Java

if (filteredBogies.isEmpty()) {
        System.out.println("No bogies match the filter condition.");
} else {
        for (Bogie b : filteredBogies) {
        System.out.println(b.name + " -> Capacity: " + b.capacity);
    }
}

// ===== UC9: Group Bogies by Type =====
            System.out.println("\n--- UC9: Group Bogies by Type ---");

Map<String, List<Bogie>> grouped = bogieList.stream()
        .collect(Collectors.groupingBy(b -> b.name));

if (grouped.isEmpty()) {
        System.out.println("No bogies to group.");
} else {
        for (Map.Entry<String, List<Bogie>> entry : grouped.entrySet()) {
        System.out.println(entry.getKey() + " :");
        for (Bogie b : entry.getValue()) {
        System.out.println("   " + b.name + " -> Capacity: " + b.capacity);
            }
        }
}

// ===== UC10: Count Total Seats using reduce() =====
                    System.out.println("\n--- UC10: Total Seating Capacity ---");

int totalSeats = bogieList.stream()
        .map(b -> b.capacity)        // extract capacity
        .reduce(0, Integer::sum);    // sum all values

System.out.println("Total Seating Capacity: " + totalSeats);

// ===== UC11: Validate Train ID & Cargo Codes (Regex) =====
System.out.println("\n--- UC11: Validate Train ID & Cargo Codes ---");

String trainId = "TRN-1234";
String cargoCode = "PET-AB";

Pattern trainPattern = Pattern.compile("TRN-\\d{4}");
Pattern cargoPattern = Pattern.compile("PET-[A-Z]{2}");

Matcher trainMatcher = trainPattern.matcher(trainId);
Matcher cargoMatcher = cargoPattern.matcher(cargoCode);

boolean isTrainValid = trainMatcher.matches();
System.out.println("Train ID (" + trainId + ") valid: " + isTrainValid);

boolean isCargoValid = cargoMatcher.matches();
System.out.println("Cargo Code (" + cargoCode + ") valid: " + isCargoValid);

// ===== UC12: Safety Compliance Check for Goods Bogies =====
System.out.println("\n--- UC12: Safety Compliance Check ---");

List<GoodsBogie> goodsList = new ArrayList<>();

goodsList.add(new GoodsBogie("Cylindrical", "Petroleum"));
        goodsList.add(new GoodsBogie("Rectangular", "Coal"));
        goodsList.add(new GoodsBogie("Open", "Grain"));

boolean isSafe = goodsList.stream()
        .allMatch(b ->
                !b.type.equalsIgnoreCase("Cylindrical") ||
                        b.cargo.equalsIgnoreCase("Petroleum")
        );

System.out.println("Train Safety Compliance: " + isSafe);

// ===== UC13: Performance Comparison (Loops vs Streams) =====
System.out.println("\n--- UC13: Performance Comparison ---");

List<Bogie> perfList = new ArrayList<>();

for (int i = 0; i < 100000; i++) {
        perfList.add(new Bogie("Sleeper", 72));
        perfList.add(new Bogie("AC Chair", 56));
        perfList.add(new Bogie("First Class", 24));
        }

long startLoop = System.nanoTime();

List<Bogie> loopResult = new ArrayList<>();
for (Bogie b : perfList) {
        if (b.capacity > 60) {
        loopResult.add(b);
    }
            }

long endLoop = System.nanoTime();
long loopTime = endLoop - startLoop;

long startStream = System.nanoTime();

List<Bogie> streamResult = perfList.stream()
        .filter(b -> b.capacity > 60)
        .toList(); // replace if needed

long endStream = System.nanoTime();
long streamTime = endStream - startStream;

System.out.println("Loop Result Size: " + loopResult.size());
        System.out.println("Stream Result Size: " + streamResult.size());

        System.out.println("Loop Time (ns): " + loopTime);
System.out.println("Stream Time (ns): " + streamTime);

// ===== UC14: Handle Invalid Bogie Capacity =====
System.out.println("\n--- UC14: Invalid Bogie Capacity Handling ---");

try {

PassengerBogie p1 = new PassengerBogie("Sleeper", 72);
PassengerBogie p2 = new PassengerBogie("AC Chair", 56);

    System.out.println("Created bogies successfully:");
    System.out.println(p1.name + " -> " + p1.capacity);
    System.out.println(p2.name + " -> " + p2.capacity);

PassengerBogie p3 = new PassengerBogie("First Class", 0);

} catch (InvalidCapacityException e) {
        System.out.println(e.getMessage());
        }

// ===== UC15: Safe Cargo Assignment (try-catch-finally) =====
        System.out.println("\n--- UC15: Safe Cargo Assignment ---");

GoodsBogie g1 = new GoodsBogie("Cylindrical", "Petroleum"); // valid
GoodsBogie g2 = new GoodsBogie("Rectangular", "Coal");      // will fail

try {
assignCargo(g1, "Petroleum"); // valid
} catch (CargoSafetyException e) {
        System.out.println("Error: " + e.getMessage());
        } finally {
        System.out.println("Assignment completed for g1");
}

        try {
assignCargo(g2, "Petroleum"); // invalid
} catch (CargoSafetyException e) {
        System.out.println("Error: " + e.getMessage());
        } finally {
        System.out.println("Assignment completed for g2");
}

        System.out.println("System running normally after cargo checks.");