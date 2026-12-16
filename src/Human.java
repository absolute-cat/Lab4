/**
 * Людина — базовий клас для всіх видів пасажирів.
 */
public abstract class Human {
    private final String name;

    protected Human(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    /** Назва виду пасажира для виводу. */
    public abstract String getRole();

    @Override
    public String toString() {
        return getRole() + " " + name;
    }
}
