package web.service;

import org.springframework.stereotype.Service;
import web.model.Car;

import javax.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;

@Service
public class CarServiceImpl implements CarService {
    private final List<Car> cars = new ArrayList<>();

    @PostConstruct
    public void initListCars() {
        cars.add(new Car("Aston Martin", "red", 2000));
        cars.add(new Car("Moskvich", "blue", 1999));
        cars.add(new Car("Niva", "green", 1995));
        cars.add(new Car("Porsche", "black", 2002));
        cars.add(new Car("Xiaomi", "orange", 2022));
    }

    @Override
    public List<Car> getCars(int n) {
        if (n >= 5) {
            return cars;
        }
        return cars.subList(0, n);
    }
}