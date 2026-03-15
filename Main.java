package main;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        ChampionshipManager manager = ChampionshipManager.getInstance();

        RallyCar gravelToyota = new GravelCar("Toyota", "GR Yaris Rally1", 380, 25.0);
        RallyCar asphaltToyota = new AsphaltCar("Toyota", "GR Yaris Rally1", 380, 5.0);

        RallyCar gravelHyundai = new GravelCar("Hyundai", "i20 N Rally1", 370, 24.0);
        RallyCar asphaltHyundai = new AsphaltCar("Hyundai", "i20 N Rally1", 370, 6.0);

        RallyCar gravelFord = new GravelCar("Ford", "Puma Rally1", 360, 23.0);
        RallyCar asphaltFord = new AsphaltCar("Ford", "Puma Rally1", 360, 7.0);

        Driver ogier = new Driver("Sebastien Ogier", "France", gravelToyota);
        Driver rovanpera = new Driver("Kalle Rovanpera", "Finland", gravelToyota);
        Driver tanak = new Driver("Ott Tanak", "Estonia", gravelHyundai);
        Driver neuville = new Driver("Thierry Neuville", "Belgium", gravelFord);

        manager.registerDriver(ogier);
        manager.registerDriver(rovanpera);
        manager.registerDriver(tanak);
        manager.registerDriver(neuville);

        RallyRaceResult rallyFinland = new RallyRaceResult("Rally Finland", "Jyvaskyla");
        rallyFinland.recordResult(ogier, 1, 25);
        rallyFinland.recordResult(tanak, 2, 18);
        rallyFinland.recordResult(rovanpera, 3, 15);
        rallyFinland.recordResult(neuville, 4, 12);
        manager.addRaceResult(rallyFinland);

        ogier.switchCar(asphaltToyota);
        rovanpera.switchCar(asphaltToyota);
        tanak.switchCar(asphaltHyundai);
        neuville.switchCar(asphaltFord);

        RallyRaceResult monteCarlo = new RallyRaceResult("Monte Carlo Rally", "Monaco");
        monteCarlo.recordResult(rovanpera, 1, 25);
        monteCarlo.recordResult(neuville, 2, 18);
        monteCarlo.recordResult(ogier, 3, 15);
        monteCarlo.recordResult(tanak, 4, 12);
        manager.addRaceResult(monteCarlo);

        System.out.println("===== CHAMPIONSHIP STANDINGS =====");
        List<Driver> standings = ChampionshipManager.getChampionshipStandings();
        int rank = 1;
        for (Driver driver : standings) {
            System.out.println(rank + ". " + driver);
            rank++;
        }

        System.out.println();
        System.out.println("===== CHAMPIONSHIP LEADER =====");
        Driver leader = ChampionshipManager.getLeadingDriver();
        if (leader != null) {
            System.out.println(leader.getName() + " with " + leader.getPoints() + " points");
        }

        System.out.println();
        System.out.println("===== CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total Drivers: " + Driver.getTotalDrivers());
        System.out.println("Total Races: " + ChampionshipStatistics.countTotalRacesHeld());
        System.out.printf("Average Points Per Driver: %.2f%n",
                ChampionshipStatistics.calculateAveragePointsPerDriver(manager.getDrivers()));
        System.out.println("Most Successful Country: " +
                ChampionshipStatistics.findMostSuccessfulCountry(manager.getDrivers()));
        System.out.println("Total Championship Points: " +
                ChampionshipManager.getTotalChampionshipPoints());

        System.out.println();
        System.out.println("===== RACE RESULTS =====");
        for (RallyRaceResult race : manager.getRaces()) {
            race.printResults();
        }

        System.out.println();
        System.out.println("===== CAR PERFORMANCE RATINGS =====");
        System.out.printf("Gravel Car Performance: %.1f%n", gravelToyota.calculatePerformance());
        System.out.printf("Asphalt Car Performance: %.1f%n", asphaltToyota.calculatePerformance());
    }
}