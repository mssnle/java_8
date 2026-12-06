package pract8.app;

import pract8.exception.MeasurementNotFoundException;
import pract8.exception.UnrealisticBmiException;
import pract8.model.BmiCategory;
import pract8.model.Measurement;
import pract8.model.Person;
import pract8.model.PersonType;
import pract8.service.BmiService;

import java.util.List;
import java.util.Map;

import java.util.Scanner;

public class BmiApp {

    private final ConsoleInput input;
    private final BmiService service;

    public BmiApp(Scanner scanner, BmiService service) {
        this.service = service;
        this.input = new ConsoleInput(scanner);
    }

    public void run() {
        boolean isRunning = true;
        while (isRunning) {
            showMenu();
            MenuAction action = readMenuAction();

            switch (action) {
                case CALCULATE -> calculate();
                case HISTORY -> showHistory();
                case FIND -> find();
                case STATISTICS -> showStatistics();
                case ABOUT -> showAbout();
                case EXIT -> {
                    isRunning = false;
                    System.out.println("\nСпасибо за использование программы!");
                }
            }
        }
    }

    private void calculate() {
        System.out.println("\nРасчёт индекса массы тела (ИМТ)");
        PersonType type = readPersonType();
        try {
            Person person = createPerson(type);
            Measurement m = service.register(person);
            printResult(person, m);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка ввода: " + e.getMessage());
        } catch (java.io.IOException e) {
            System.out.println("Ошибка сохранения: " + e.getMessage());
        } catch (UnrealisticBmiException e) {
            System.out.println("Измерение не сохранено. " + e.getMessage());
        }
    }

    private void showHistory() {
        System.out.println("\nИстория измерений (по возрастанию ИМТ):");
        List<Measurement> list = service.getHistorySorted();
        if (list.isEmpty()) {
            System.out.println("Пока нет измерений.");
            return;
        }
        printMeasurements(list);
    }

    private void find() {
        String name = input.readWord("\nВведите имя для поиска: ");
        try {
            List<Measurement> found = service.findByName(name);
            System.out.println("Найдено измерений: " + found.size());
            printMeasurements(found);
        } catch (MeasurementNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private void showStatistics() {
        System.out.println("\nСтатистика по категориям:");
        Map<BmiCategory, Integer> counts = service.countByCategory();
        for (BmiCategory c : BmiCategory.values()) {
            System.out.printf("  %-18s : %d%n", c.getTitle(), counts.get(c));
        }
        try {
            System.out.printf("Средний ИМТ: %.2f%n", service.averageBmi());
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }

    private void showAbout() {
        System.out.println("\nИнформация о программе");
        System.out.println("Калькулятор индекса массы тела (ИМТ = вес / рост^2).");
        System.out.println("Учитывает тип человека: для спортсменов и людей 65+ норма своя.");
        System.out.println("Все измерения сохраняются в историю, по ней можно искать и смотреть статистику.");
    }

    private Person createPerson(PersonType type) {
        String name = input.readWord("Введите имя: ");
        double weight = input.readDouble("Введите вес в кг: ");
        double height = input.readDouble("Введите рост в см: ");

        return switch (type) {
            case REGULAR -> Person.regular(name, weight, height);
            case ATHLETE -> {
                String sport = input.readWord("Вид спорта (одним словом): ");
                double muscle = input.readDouble("Процент мышечной массы: ");
                yield Person.athlete(name, weight, height, sport, muscle);
            }
            case SENIOR -> {
                int age = input.readInt("Возраст: ");
                yield Person.senior(name, weight, height, age);
            }
        };
    }

    private void printResult(Person person, Measurement m) {
        System.out.printf("%nВаш ИМТ: %.2f (%s)%n", m.bmi(), person.getNormDescription());
        System.out.println("Результат: у вас " + m.category().getTitle() + ".");
        System.out.println("Совет: " + m.category().getAdvice());
    }

    private void printMeasurements(List<Measurement> list) {
        for (Measurement m : list) {
            System.out.printf("  %-12s %-22s ИМТ %5.2f  %-18s %s%n",
                    m.name(), m.personType().getTitle(), m.bmi(), m.category().getTitle(), m.date());
        }
    }

    private void showMenu() {
        System.out.println("\nГЛАВНОЕ МЕНЮ");
        for (MenuAction a : MenuAction.values()) {
            System.out.println(a.getCode() + ". " + a.getTitle());
        }
    }

    private MenuAction readMenuAction() {
        while (true) {
            int code = input.readInt("Выберите пункт меню (1-" + MenuAction.values().length + "): ");
            try {
                return MenuAction.fromCode(code);
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private PersonType readPersonType() {
        for (PersonType t : PersonType.values()) {
            System.out.println(t.getCode() + ". " + t.getTitle());
        }
        while (true) {
            int code = input.readInt("Выберите тип: ");
            try {
                return PersonType.fromCode(code);
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }
}
