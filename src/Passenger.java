/**
 * Звичайний пасажир.
 */
public class Passenger extends Human {
    public Passenger(String name) {
        super(name);
    }

    @Override
    public String getRole() {
        return "Пасажир";
    }
}
