package pract8.app;

public enum MenuAction {

    CALCULATE(1, "Выполнить расчёт ИМТ"),
    HISTORY(2, "История измерений"),
    FIND(3, "Найти измерения по имени"),
    STATISTICS(4, "Статистика"),
    ABOUT(5, "Информация о программе"),
    EXIT(6, "Выход");

    private final int code;
    private final String title;

    MenuAction(int code, String title) {
        this.code = code;
        this.title = title;
    }

    public int getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public static MenuAction fromCode(int code) {
        for (MenuAction action : values()) {
            if (action.code == code) {
                return action;
            }
        }
        throw new IllegalArgumentException("Нет пункта меню с номером " + code);
    }
}

