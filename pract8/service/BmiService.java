package pract8.service;

import pract8.exception.MeasurementNotFoundException;
import pract8.exception.UnrealisticBmiException;
import pract8.model.BmiCategory;
import pract8.model.Measurement;
import pract8.model.Person;

import pract8.storage.MeasurementStore;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class BmiService {

    private static final double MIN_REAL_BMI = 10.0;
    private static final double MAX_REAL_BMI = 70.0;

    private final List<Measurement> history;
    private final MeasurementStore store;

    public BmiService(MeasurementStore store) throws IOException {
        this.store = store;
        this.history = store.load();
    }

    public Measurement register(Person person) throws IOException {
        double bmi = person.getBmi();
        if (bmi < MIN_REAL_BMI || bmi > MAX_REAL_BMI) {
            throw new UnrealisticBmiException(bmi, MIN_REAL_BMI, MAX_REAL_BMI);
        }
        Measurement m = Measurement.of(person);
        List<Measurement> updated = new ArrayList<>(history);
        updated.add(m);
        store.save(updated);
        history.add(m);
        return m;
    }

    public List<Measurement> getHistorySorted() {
        List<Measurement> sorted = new ArrayList<>(history);
        Collections.sort(sorted);
        return Collections.unmodifiableList(sorted);
    }

    public List<Measurement> findByName(String name) throws MeasurementNotFoundException {
        List<Measurement> found = new ArrayList<>();
        for (Measurement m : history) {
            if (m.name().equalsIgnoreCase(name)) {
                found.add(m);
            }
        }
        if (found.isEmpty()) {
            throw new MeasurementNotFoundException(name);
        }
        return found;
    }

    public Map<BmiCategory, Integer> countByCategory() {
        Map<BmiCategory, Integer> counts = new EnumMap<>(BmiCategory.class);
        for (BmiCategory c : BmiCategory.values()) {
            counts.put(c, 0);
        }
        for (Measurement m : history) {
            counts.merge(m.category(), 1, Integer::sum);
        }
        return counts;
    }

    public double averageBmi() {
        if (history.isEmpty()) {
            throw new IllegalStateException("Нельзя посчитать средний ИМТ: ещё нет ни одного измерения");
        }
        double sum = 0;
        for (Measurement m : history) {
            sum += m.bmi();
        }
        return sum / history.size();
    }
}


