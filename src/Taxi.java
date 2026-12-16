/**
 * Таксі: може перевозити будь-яких пасажирів (будь-який підтип Human).
 */
public class Taxi<T extends Human> extends Car<T> {
    public Taxi(String name, int maxSeats) {
        super(name, maxSeats);
    }
}
