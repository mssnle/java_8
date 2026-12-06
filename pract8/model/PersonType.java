package pract8.model;

public enum PersonType {

    REGULAR(1, "Взрослый"),
    ATHLETE(2, "Спортсмен"),
    SENIOR(3, "Пожилой человек (65+)");

    private final int code;
    private final String title;

    PersonType(int code, String title) {
        this.code = code;
        this.title = title;
    }

    public int getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public static PersonType fromCode(int code) {
        for (PersonType type : values()) {
            if (type.code == code) {
                return type;
            }
        }
        throw new IllegalArgumentException("Нет типа с номером " + code);
    }
}

