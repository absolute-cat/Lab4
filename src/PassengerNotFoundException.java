/**
 * Виключна ситуація: вказаного пасажира немає в транспортному засобі.
 */
public class PassengerNotFoundException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public PassengerNotFoundException(String message) {
        super(message);
    }
}
