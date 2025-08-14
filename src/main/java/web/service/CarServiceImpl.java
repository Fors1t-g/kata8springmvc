package web.service;

import org.springframework.stereotype.Service;
import web.model.Car;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class CarServiceImpl implements CarService {
    private final List<Car> cars = new ArrayList<>();

    public CarServiceImpl() {
        cars.add(new Car("BMW", "Black", 2018));
        cars.add(new Car("Toyota", "Yellow", 2012));
        cars.add(new Car("Mercedes", "Green", 2006));
        cars.add(new Car("Audi", "Brown", 2014));
        cars.add(new Car("Volkswagen", "Purple", 2003));
    }

    @Override
    public List<Car> listCars(Integer count) {
        if (cars.isEmpty()) return Collections.emptyList();
        if (count == null || count >= cars.size()) {
            return cars;
        }
        if (count <= 0) {
            return Collections.emptyList();
        }
        return cars.subList(0, count);

    }
}
