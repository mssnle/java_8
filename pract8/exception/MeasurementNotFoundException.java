package pract8.exception;

public class MeasurementNotFoundException extends Exception {

    private final String name;

    public MeasurementNotFoundException(String name) {
        super("Измерения для «" + name + "» не найдены. Сначала выполните расчёт ИМТ для этого человека.");
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

