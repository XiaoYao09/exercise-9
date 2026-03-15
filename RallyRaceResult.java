package main;
import java.util.LinkedHashMap;
import java.util.Map;

public class RallyRaceResult implements RaceResult {
    private String raceName;
    private String location;
    private Map<Driver, Integer> results;
    private Map<Driver, Integer> positions;

    public RallyRaceResult(String raceName, String location) {
        this.raceName = raceName;
        this.location = location;
        this.results = new LinkedHashMap<>();
        this.positions = new LinkedHashMap<>();
    }

    public String getRaceName() {
        return raceName;
    }

    public String getLocation() {
        return location;
    }

    @Override
    public void recordResult(Driver driver, int position, int points) {
        positions.put(driver, position);
        results.put(driver, points);
        driver.addPoints(points);
    }

    @Override
    public int getPosition(Driver driver) {
        return positions.getOrDefault(driver, -1);
    }

    @Override
    public Map<Driver, Integer> getResults() {
        return results;
    }

    public Map<Driver, Integer> getPositions() {
        return positions;
    }

    public void printResults() {
        System.out.println("Race: " + raceName + " (" + location + ")");
        for (Map.Entry<Driver, Integer> entry : results.entrySet()) {
            Driver driver = entry.getKey();
            int points = entry.getValue();
            int position = getPosition(driver);
            System.out.println(" Position " + position + ": " + driver.getName() + " - " + points + " points");
        }
    }
}