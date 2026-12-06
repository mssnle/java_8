package pract8.app;

import java.util.NoSuchElementException;
import java.util.Scanner;

final class ConsoleInput {
    private final Scanner scanner;

    ConsoleInput(Scanner scanner) {
        this.scanner = scanner;
    }
    int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            checkInputNotEnded();
            if (scanner.hasNextInt()) {
                return scanner.nextInt();
            }
            System.out.println("Ошибка: необходимо ввести целое число");
            scanner.next();
        }
    }

    double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            checkInputNotEnded();
            if (scanner.hasNextDouble()) {
                double value = scanner.nextDouble();
                if (Double.isFinite(value)) return value;
                System.out.println("Введите конечное число");
                continue;
            }
            System.out.println("Ошибка: необходимо ввести число");
            scanner.next();
        }
    }

    String readWord(String prompt) {
        System.out.print(prompt);
        return scanner.next();
    }

    private void checkInputNotEnded() {
        if (!scanner.hasNext()) {
            throw new NoSuchElementException("Ввод закончился");
        }
    }
}



