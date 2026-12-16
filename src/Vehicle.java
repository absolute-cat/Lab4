import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/**
 * Транспортний засіб, що перевозить пасажирів типу T.
 * Параметр T extends Human обмежує, кого можна посадити в цей транспорт.
 */
public abstract class Vehicle<T extends Human> {
    private final String name;
    private final int maxSeats;
    private final List<T> passengers = new ArrayList<>();

    protected Vehicle(String name, int maxSeats) {
        if (maxSeats <= 0) {
            throw new IllegalArgumentException("Кількість місць має бути додатною");
        }
        this.name = name;
        this.maxSeats = maxSeats;
    }

    public String getName() {
        return name;
    }

    /** Максимальна кількість місць. */
    public int getMaxSeats() {
        return maxSeats;
    }

    /** Кількість зайнятих місць. */
    public int getOccupiedSeats() {
        return passengers.size();
    }

    /** Посадка пасажира. Якщо всі місця зайнято — NoFreeSeatsException. */
    public void boardPassenger(T passenger) {
        if (passengers.size() >= maxSeats) {
            throw new NoFreeSeatsException("У транспорті \"" + name + "\" немає вільних місць ("
                    + maxSeats + " з " + maxSeats + "), " + passenger + " не може сісти");
        }
        passengers.add(passenger);
    }

    /**
     * Посадка групи пасажирів. Wildcard "? extends T" дозволяє передати, наприклад,
     * List<Policeman> у Bus<Human>.
     */
    public void boardAll(Collection<? extends T> group) {
        for (T passenger : group) {
            boardPassenger(passenger);
        }
    }

    /** Висадка пасажира. Якщо його немає в транспорті — PassengerNotFoundException. */
    public void dropPassenger(T passenger) {
        if (!passengers.remove(passenger)) {
            throw new PassengerNotFoundException(passenger + " не їде в транспорті \"" + name + "\"");
        }
    }

    public List<T> getPassengers() {
        return Collections.unmodifiableList(passengers);
    }

    @Override
    public String toString() {
        return name + " (" + getOccupiedSeats() + "/" + maxSeats + "): " + passengers;
    }
}
