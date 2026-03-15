package main;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ChampionshipStatistics {

    public static double calculateAveragePointsPerDriver(List<Driver> drivers) {
        if (drivers == null || drivers.isEmpty()) {
            return 0.0;
        }

        int total = 0;
        for (Driver driver : drivers) {
            total += driver.getPoints();
        }

        return (double) total / drivers.size();
    }

    public static String findMostSuccessfulCountry(List<Driver> drivers) {
        if (drivers == null || drivers.isEmpty()) {
            return "No data";
        }

        Map<String, Integer> countryPoints = new HashMap<>();

        for (Driver driver : drivers) {
            countryPoints.put(
                    driver.getCountry(),
                    countryPoints.getOrDefault(driver.getCountry(), 0) + driver.getPoints()
            );
        }

        String bestCountry = "No data";
        int maxPoints = -1;

        for (Map.Entry<String, Integer> entry : countryPoints.entrySet()) {
            if (entry.getValue() > maxPoints) {
                maxPoints = entry.getValue();
                bestCountry = entry.getKey();
            }
        }

        return bestCountry;
    }

    public static int countTotalRacesHeld() {
        return ChampionshipManager.getTotalRaces();
    }
}