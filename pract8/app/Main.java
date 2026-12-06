package pract8.app;

import pract8.service.BmiService;
import pract8.storage.MeasurementStore;
import java.io.IOException;
import java.nio.file.Path;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            var store = new MeasurementStore(Path.of("data", "measurements.csv"));
            new BmiApp(scanner, new BmiService(store)).run();
        } catch (IOException e) {
            System.err.println("Ошибка открытия истории: " + e.getMessage());
        } catch (NoSuchElementException e) {
            System.out.println("\nВвод завершён, программа остановлена.");
        }
    }
}


