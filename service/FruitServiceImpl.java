package com.service;

import com.dao.FruitDao;
import com.dao.FruitDaoImpl;
import com.model.Fruit;
import java.util.List;

public class FruitServiceImpl implements FruitService {
    private FruitDao dao = new FruitDaoImpl();

    @Override
    public void addFruit(Fruit fruit) {
        dao.addFruit(fruit);
    }

    @Override
    public List<Fruit> getAllFruits() {
        return dao.getAllFruits();
    }

    @Override
    public void updateFruit(Fruit fruit) {
        dao.updateFruit(fruit);
    }

    @Override
    public void deleteFruit(int id) {
        dao.deleteFruit(id);
    }

    @Override
    public Fruit getFruitById(int id) {
        return dao.getFruitById(id);
    }
}
