package pract8.model;

public enum BmiCategory {

    UNDERWEIGHT("недостаточный вес", "Стоит пересмотреть рацион и проконсультироваться с врачом."),
    NORMAL("нормальный вес", "Отличный результат, поддерживайте текущий образ жизни."),
    OVERWEIGHT("избыточный вес", "Рекомендуется больше двигаться и следить за питанием.");

    private final String title;
    private final String advice;

    BmiCategory(String title, String advice) {
        this.title = title;
        this.advice = advice;
    }

    public String getTitle() {
        return title;
    }

    public String getAdvice() {
        return advice;
    }

    public static BmiCategory of(double bmi, double low, double high) {
        if (bmi < low) {
            return UNDERWEIGHT;
        } else if (bmi < high) {
            return NORMAL;
        } else {
            return OVERWEIGHT;
        }
    }
}

