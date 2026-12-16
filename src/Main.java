import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * Демонстрація роботи транспортних засобів і дороги.
 */
public class Main {
    private static final PrintStream out = new PrintStream(System.out, true, StandardCharsets.UTF_8);

    public static void main(String[] args) {
        Passenger anna = new Passenger("Анна");
        Passenger ivan = new Passenger("Іван");
        Firefighter petro = new Firefighter("Петро");
        Firefighter oleh = new Firefighter("Олег");
        Policeman maria = new Policeman("Марія");
        Policeman taras = new Policeman("Тарас");
        Firefighter serhii = new Firefighter("Сергій");
        Policeman olena = new Policeman("Олена");

        // Автобус і таксі приймають будь-яких людей
        Bus<Human> bus = new Bus<>("Автобус №25", 30);
        Taxi<Human> taxi = new Taxi<>("Таксі", 4);
        // Пожежна і поліцейська машини — лише своїх
        FireTruck fireTruck = new FireTruck("Пожежна машина", 2);
        PoliceCar policeCar = new PoliceCar("Поліцейська машина", 4);

        out.println("=== Посадка пасажирів ===");
        bus.boardPassenger(anna);
        bus.boardPassenger(serhii);
        bus.boardAll(List.of(maria, taras));   // List<Policeman> у Bus<Human> — працює завдяки wildcard
        taxi.boardPassenger(ivan);
        fireTruck.boardPassenger(petro);
        fireTruck.boardPassenger(oleh);
        policeCar.boardPassenger(olena);
        // fireTruck.boardPassenger(anna);      // не скомпілюється: Passenger не є Firefighter
        // policeCar.boardPassenger(petro);     // не скомпілюється: Firefighter не є Policeman

        printVehicle(bus);
        printVehicle(taxi);
        printVehicle(fireTruck);
        printVehicle(policeCar);

        out.println("\n=== Виключні ситуації ===");
        try {
            fireTruck.boardPassenger(new Firefighter("Василь"));
        } catch (NoFreeSeatsException e) {
            out.println("NoFreeSeatsException: " + e.getMessage());
        }
        try {
            taxi.dropPassenger(anna);
        } catch (PassengerNotFoundException e) {
            out.println("PassengerNotFoundException: " + e.getMessage());
        }

        out.println("\n=== Висадка ===");
        bus.dropPassenger(anna);
        out.println(anna + " вийшла з автобуса");
        printVehicle(bus);

        out.println("\n=== Дорога ===");
        Road road = new Road();
        road.addCarToRoad(bus);
        road.addCarToRoad(taxi);
        road.addCarToRoad(fireTruck);
        road.addCarToRoad(policeCar);
        out.println("Транспортних засобів на дорозі: " + road.carsInRoad.size());
        out.println("Людей на дорозі: " + road.getCountOfHumans());
    }

    private static void printVehicle(Vehicle<? extends Human> vehicle) {
        out.println(vehicle.getName() + ": зайнято " + vehicle.getOccupiedSeats() + " з "
                + vehicle.getMaxSeats() + " місць " + vehicle.getPassengers());
    }
}
