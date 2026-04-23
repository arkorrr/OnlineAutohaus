package com.example.onlineautohaus.repository;

import com.example.onlineautohaus.R;
import com.example.onlineautohaus.model.Car;

import java.util.ArrayList;
import java.util.List;

public class CarRepository
{
    private static final List<Car> cars = new ArrayList<>();

    static {
        cars.add(new Car("Toyota", "Camry", 2020, "Отличное состояние", 15000, R.drawable.ic_launcher_background));
        cars.add(new Car("BMW", "X5", 2018, "Полный привод", 25000, R.drawable.ic_launcher_foreground));
        cars.add(new Car("Audi", "A6", 2019, "Бизнес-класс", 22000, R.drawable.ic_launcher_background));
        cars.add(new Car("Mercedes", "C-Class", 2021, "Новый салон", 28000, R.drawable.ic_launcher_foreground));
    }

    public static List<Car> getCars() {
        return cars;
    }
}
