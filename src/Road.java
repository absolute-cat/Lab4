import java.util.ArrayList;
import java.util.List;

/**
 * Ділянка дороги з автомобілями. Рахує, скільки людей перевозиться на цій ділянці.
 */
public class Road {
    // Wildcard "? extends Human": на дорозі можуть бути транспортні засоби з будь-якими пасажирами
    public List<Vehicle<? extends Human>> carsInRoad = new ArrayList<>();

    /** Загальна кількість людей у всіх транспортних засобах на дорозі. */
    public int getCountOfHumans() {
        int count = 0;
        for (Vehicle<? extends Human> vehicle : carsInRoad) {
            count += vehicle.getOccupiedSeats();
        }
        return count;
    }

    /** Додає на дорогу транспортний засіб з будь-яким типом пасажирів. */
    public void addCarToRoad(Vehicle<? extends Human> car) {
        carsInRoad.add(car);
    }
}
