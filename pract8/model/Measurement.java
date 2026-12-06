package pract8.model;

import java.time.LocalDate;

public record Measurement(String name, PersonType personType, double bmi,
                          BmiCategory category, LocalDate date)
        implements Comparable<Measurement> {

    public Measurement {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя не может быть пустым");
        }
        if (personType == null || category == null || date == null) {
            throw new IllegalArgumentException("Тип, категория и дата обязательны");
        }
        if (!Double.isFinite(bmi) || bmi <= 0) {
            throw new IllegalArgumentException("ИМТ должен быть больше 0: " + bmi);
        }
    }

    public static Measurement of(Person person) {
        return new Measurement(person.getName(), person.getType(),
                person.getBmi(), person.getCategory(), LocalDate.now());
    }

    @Override
    public int compareTo(Measurement other) {
        return Double.compare(this.bmi, other.bmi);
    }
}


