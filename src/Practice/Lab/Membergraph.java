package Practice.Lab;

import java.util.HashMap;
import java.util.Map;

public class Membergraph {
    public static long countPairs(int[] astronautIDs) {
        // Count the number of astronauts from each country
        Map<Integer, Integer> countryCounts = new HashMap<>();
        for (int astronautID : astronautIDs) {
            countryCounts.put(astronautID, countryCounts.getOrDefault(astronautID, 0) + 1);
        }

        // Calculate the total number of pairs within each country
        long totalPairs = 0;
        for (int count : countryCounts.values()) {
            // For each country, there can be count*(count-1)/2 pairs
            totalPairs += (long) count * (count - 1) / 2;
        }

        // Calculate the total number of pairs of astronauts from different countries
        long differentCountryPairs = 0;
        for (int count : countryCounts.values()) {
            differentCountryPairs += (long) count * (astronautIDs.length - count);
        }

        // Divide by 2 to avoid counting pairs twice (A with B and B with A)
        return differentCountryPairs / 2;
    }

    public static void main(String[] args) {
        int[] astronautIDs = { 1, 2, 3, 4, 5, 1, 6, 7 };
        long result = countPairs(astronautIDs);
        System.out.println("Number of pairs from different countries: " + result);
    }
}

