import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Модульні тести наповнення транспортних засобів різними типами пасажирів.
 */
class VehicleTest {
    private Passenger passenger;
    private Firefighter firefighter;
    private Policeman policeman;

    @BeforeEach
    void setUp() {
        passenger = new Passenger("Анна");
        firefighter = new Firefighter("Петро");
        policeman = new Policeman("Марія");
    }

    @Test
    @DisplayName("Новий транспорт порожній, максимальна кількість місць задана в конструкторі")
    void newVehicleIsEmpty() {
        Bus<Human> bus = new Bus<>("Автобус", 30);
        assertEquals(30, bus.getMaxSeats());
        assertEquals(0, bus.getOccupiedSeats());
    }

    @Test
    @DisplayName("Автобус перевозить пасажирів усіх типів")
    void busTakesAnyHuman() {
        Bus<Human> bus = new Bus<>("Автобус", 30);
        bus.boardPassenger(passenger);
        bus.boardPassenger(firefighter);
        bus.boardPassenger(policeman);
        assertEquals(3, bus.getOccupiedSeats());
        assertTrue(bus.getPassengers().contains(firefighter));
    }

    @Test
    @DisplayName("Таксі перевозить пасажирів усіх типів")
    void taxiTakesAnyHuman() {
        Taxi<Human> taxi = new Taxi<>("Таксі", 4);
        taxi.boardPassenger(passenger);
        taxi.boardPassenger(policeman);
        assertEquals(2, taxi.getOccupiedSeats());
    }

    @Test
    @DisplayName("Пожежна машина перевозить пожежників")
    void fireTruckTakesFirefighters() {
        FireTruck truck = new FireTruck("Пожежна машина", 6);
        truck.boardPassenger(firefighter);
        truck.boardPassenger(new Firefighter("Олег"));
        assertEquals(2, truck.getOccupiedSeats());
        // truck.boardPassenger(passenger); — помилка компіляції: Passenger не є Firefighter
    }

    @Test
    @DisplayName("Поліцейська машина перевозить поліцейських")
    void policeCarTakesPolicemen() {
        PoliceCar car = new PoliceCar("Поліцейська машина", 4);
        car.boardPassenger(policeman);
        assertEquals(1, car.getOccupiedSeats());
        // car.boardPassenger(firefighter); — помилка компіляції: Firefighter не є Policeman
    }

    @Test
    @DisplayName("Посадка групи пасажирів підтипу (wildcard ? extends T)")
    void boardAllAcceptsSubtypeList() {
        Bus<Human> bus = new Bus<>("Автобус", 10);
        List<Policeman> patrol = List.of(policeman, new Policeman("Тарас"));
        bus.boardAll(patrol);
        assertEquals(2, bus.getOccupiedSeats());
    }

    @Test
    @DisplayName("Посадка в заповнений транспорт кидає NoFreeSeatsException")
    void boardingFullVehicleThrows() {
        Taxi<Human> taxi = new Taxi<>("Таксі", 2);
        taxi.boardPassenger(passenger);
        taxi.boardPassenger(firefighter);
        assertThrows(NoFreeSeatsException.class, () -> taxi.boardPassenger(policeman));
        assertEquals(2, taxi.getOccupiedSeats());
    }

    @Test
    @DisplayName("Висадка пасажира звільняє місце")
    void dropPassengerFreesSeat() {
        Bus<Human> bus = new Bus<>("Автобус", 30);
        bus.boardPassenger(passenger);
        bus.boardPassenger(firefighter);
        bus.dropPassenger(passenger);
        assertEquals(1, bus.getOccupiedSeats());
        assertFalse(bus.getPassengers().contains(passenger));
    }

    @Test
    @DisplayName("Висадка пасажира, якого немає в транспорті, кидає PassengerNotFoundException")
    void droppingAbsentPassengerThrows() {
        PoliceCar car = new PoliceCar("Поліцейська машина", 4);
        car.boardPassenger(policeman);
        assertThrows(PassengerNotFoundException.class, () -> car.dropPassenger(new Policeman("Тарас")));
        assertEquals(1, car.getOccupiedSeats());
    }

    @Test
    @DisplayName("Після висадки можна знову посадити пасажира на звільнене місце")
    void seatCanBeReusedAfterDrop() {
        FireTruck truck = new FireTruck("Пожежна машина", 1);
        truck.boardPassenger(firefighter);
        truck.dropPassenger(firefighter);
        truck.boardPassenger(new Firefighter("Олег"));
        assertEquals(1, truck.getOccupiedSeats());
    }

    @Test
    @DisplayName("Транспорт з недодатною кількістю місць створити не можна")
    void invalidSeatCountThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Bus<Human>("Автобус", 0));
    }
}
