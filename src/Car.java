/**
 * Легковий автомобіль — проміжний рівень ієрархії для таксі, пожежної та поліцейської машин.
 */
public abstract class Car<T extends Human> extends Vehicle<T> {
    protected Car(String name, int maxSeats) {
        super(name, maxSeats);
    }
}
