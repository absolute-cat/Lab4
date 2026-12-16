/**
 * Поліцейський.
 */
public class Policeman extends Human {
    public Policeman(String name) {
        super(name);
    }

    @Override
    public String getRole() {
        return "Поліцейський";
    }
}
