package main;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ChampionshipManager {
    private static ChampionshipManager instance;

    private List<Driver> drivers;
    private List<RallyRaceResult> races;
    private static int totalRaces = 0;

    private ChampionshipManager() {
        drivers = new ArrayList<>();
        races = new ArrayList<>();
    }

    public static ChampionshipManager getInstance() {
        if (instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    public void registerDriver(Driver driver) {
        drivers.add(driver);
    }

    public void addRaceResult(RallyRaceResult raceResult) {
        races.add(raceResult);
        totalRaces++;
    }

    public List<Driver> getDrivers() {
        return drivers;
    }

    public List<RallyRaceResult> getRaces() {
        return races;
    }

    public static int getTotalRaces() {
        return totalRaces;
    }

    public static List<Driver> getChampionshipStandings() {
        List<Driver> standings = new ArrayList<>(getInstance().drivers);
        standings.sort(Comparator.comparingInt(Driver::getPoints).reversed());
        return standings;
    }

    public static Driver getLeadingDriver() {
        List<Driver> standings = getChampionshipStandings();
        if (standings.isEmpty()) {
            return null;
        }
        return standings.get(0);
    }

    public static int getTotalChampionshipPoints() {
        int total = 0;
        for (Driver driver : getInstance().drivers) {
            total += driver.getPoints();
        }
        return total;
    }
}