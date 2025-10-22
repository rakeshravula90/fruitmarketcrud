package com.dao;

import com.model.Fruit;
import java.util.List;

public interface FruitDao {
    void addFruit(Fruit fruit);
    List<Fruit> getAllFruits();
    void updateFruit(Fruit fruit);
    void deleteFruit(int id);
    Fruit getFruitById(int id);
}
