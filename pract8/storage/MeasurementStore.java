package pract8.storage;

import pract8.model.BmiCategory;
import pract8.model.Measurement;
import pract8.model.PersonType;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MeasurementStore {
    private static final List<String> HEADER = List.of("name", "type", "bmi", "category", "date");
    private final Path file;

    public MeasurementStore(Path file) {
        this.file = file.toAbsolutePath();
    }

    public List<Measurement> load() throws IOException {
        List<Measurement> history = new ArrayList<>();
        if (Files.notExists(file)) return history;
        var format = CSVFormat.DEFAULT.builder().setHeader().setSkipHeaderRecord(true).build();
        try (var reader = Files.newBufferedReader(file); var rows = format.parse(reader)) {
            if (!rows.getHeaderNames().equals(HEADER)) throw new IOException("Неверный заголовок CSV");
            for (var row : rows.getRecords()) {
                if (!row.isConsistent()) throw new IOException("Неверное число полей");
                history.add(new Measurement(row.get("name"), PersonType.valueOf(row.get("type")),
                        Double.parseDouble(row.get("bmi")), BmiCategory.valueOf(row.get("category")),
                        LocalDate.parse(row.get("date"))));
            }
        } catch (RuntimeException e) {
            throw new IOException("Ошибка чтения истории", e);
        }
        return history;
    }

    public void save(List<Measurement> history) throws IOException {
        Files.createDirectories(file.getParent());
        Path temp = Files.createTempFile(file.getParent(), "history-", ".tmp");
        try {
            try (var writer = Files.newBufferedWriter(temp); var csv = new CSVPrinter(writer, CSVFormat.DEFAULT)) {
                csv.printRecord(HEADER);
                for (Measurement m : history) {
                    csv.printRecord(m.name(), m.personType(), m.bmi(), m.category(), m.date());
                }
            }
            Files.move(temp, file, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temp);
        }
    }
}
