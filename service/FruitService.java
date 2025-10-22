package com.service;

import com.model.Fruit;
import java.util.List;

public interface FruitService {
    void addFruit(Fruit fruit);
    List<Fruit> getAllFruits();
    void updateFruit(Fruit fruit);
    void deleteFruit(int id);
    Fruit getFruitById(int id);
}
