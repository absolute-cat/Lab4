/**
 * Пожежник.
 */
public class Firefighter extends Human {
    public Firefighter(String name) {
        super(name);
    }

    @Override
    public String getRole() {
        return "Пожежник";
    }
}
