package pract8.exception;

public class UnrealisticBmiException extends RuntimeException {

    private final double bmi;

    public UnrealisticBmiException(double bmi, double min, double max) {
        super(String.format("ИМТ %.1f невозможен (допустимо от %.0f до %.0f). "
                + "Проверьте данные: рост вводится в сантиметрах, например 175, а не 1,75.", bmi, min, max));
        this.bmi = bmi;
    }

    public double getBmi() {
        return bmi;
    }
}

