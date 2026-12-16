import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Модульні тести підрахунку людей на ділянці дороги.
 */
class RoadTest {

    @Test
    @DisplayName("На порожній дорозі людей немає")
    void emptyRoadHasNoHumans() {
        assertEquals(0, new Road().getCountOfHumans());
    }

    @Test
    @DisplayName("Дорога рахує людей у транспорті з різними типами пасажирів")
    void countsHumansInAllVehicles() {
        Bus<Human> bus = new Bus<>("Автобус", 30);
        bus.boardPassenger(new Passenger("Анна"));
        bus.boardPassenger(new Firefighter("Сергій"));

        Taxi<Passenger> taxi = new Taxi<>("Таксі", 4);
        taxi.boardPassenger(new Passenger("Іван"));

        FireTruck truck = new FireTruck("Пожежна машина", 6);
        truck.boardPassenger(new Firefighter("Петро"));
        truck.boardPassenger(new Firefighter("Олег"));

        PoliceCar car = new PoliceCar("Поліцейська машина", 4);
        car.boardPassenger(new Policeman("Марія"));

        Road road = new Road();
        road.addCarToRoad(bus);
        road.addCarToRoad(taxi);
        road.addCarToRoad(truck);
        road.addCarToRoad(car);

        assertEquals(4, road.carsInRoad.size());
        assertEquals(6, road.getCountOfHumans());
    }

    @Test
    @DisplayName("Порожній транспорт на дорозі не додає людей")
    void emptyVehicleAddsNobody() {
        Road road = new Road();
        road.addCarToRoad(new PoliceCar("Поліцейська машина", 4));
        Bus<Human> bus = new Bus<>("Автобус", 30);
        bus.boardPassenger(new Passenger("Анна"));
        road.addCarToRoad(bus);
        assertEquals(1, road.getCountOfHumans());
    }

    @Test
    @DisplayName("Кількість людей оновлюється після висадки пасажира")
    void countUpdatesAfterDrop() {
        Passenger anna = new Passenger("Анна");
        Bus<Human> bus = new Bus<>("Автобус", 30);
        bus.boardPassenger(anna);
        bus.boardPassenger(new Policeman("Тарас"));
        Road road = new Road();
        road.addCarToRoad(bus);
        bus.dropPassenger(anna);
        assertEquals(1, road.getCountOfHumans());
    }
}
