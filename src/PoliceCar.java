/**
 * Поліцейська машина: перевозить тільки поліцейських.
 * Обмеження задане типом: Car<Policeman>, тож посадити іншого пасажира не дасть компілятор.
 */
public class PoliceCar extends Car<Policeman> {
    public PoliceCar(String name, int maxSeats) {
        super(name, maxSeats);
    }
}
