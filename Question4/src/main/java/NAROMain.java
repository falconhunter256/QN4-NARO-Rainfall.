import java.util.Random;
 

public class NAROMain {
 
    public static void main(String[] args) {
        final int DAYS = 30;
        int[] rainfall = new int[DAYS];
        Random rand = new Random();
 
        //  generate 30 random daily rainfall readings between 0 and 60 mm
        for (int day = 0; day < DAYS; day++) {
            rainfall[day] = rand.nextInt(61); // 0 - 60 inclusive
        }
 
        //  compute total and average
        int total = 0;
        for (int day = 0; day < DAYS; day++) {
            total += rainfall[day];
        }
        double average = (double) total / DAYS;
 
        //  count wet days (rainfall > 30 mm)
        int wetDays = 0;
        for (int day = 0; day < DAYS; day++) {
            if (rainfall[day] > 30) {
                wetDays++;
            }
        }
 
        // print the raw readings
        System.out.println("Daily rainfall readings (mm):");
        for (int day = 0; day < DAYS; day++) {
            System.out.printf("Day %2d: %2d mm%n", day + 1, rainfall[day]);
        }
 
        System.out.println("\nTotal rainfall: " + total + " mm");
        System.out.printf("Average daily rainfall: %.2f mm%n", average);
        System.out.println("Number of wet days (> 30 mm): " + wetDays);
 
        //  classify the month
        String classification;
        if (total <= 300) {
            classification = "Dry";
        } else if (total < 600) {
            classification = "Normal";
        } else {
            classification = "Flood-risk";
        }
        System.out.println("Month classification: " + classification);
    }
}