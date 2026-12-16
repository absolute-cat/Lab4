/**
 * Автобус: може перевозити будь-яких пасажирів (будь-який підтип Human).
 */
public class Bus<T extends Human> extends Vehicle<T> {
    public Bus(String name, int maxSeats) {
        super(name, maxSeats);
    }
}
