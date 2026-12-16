/**
 * Пожежна машина: перевозить тільки пожежників.
 * Обмеження задане типом: Car<Firefighter>, тож посадити іншого пасажира не дасть компілятор.
 */
public class FireTruck extends Car<Firefighter> {
    public FireTruck(String name, int maxSeats) {
        super(name, maxSeats);
    }
}
