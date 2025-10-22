package com.dao;

import com.model.Fruit;
import com.util.DbConnectionUtil;
import java.sql.*;
import java.util.*;

public class FruitDaoImpl implements FruitDao {

    @Override
    public void addFruit(Fruit fruit) {
        try (Connection conn = DbConnectionUtil.getConnection()) {
            String sql = "INSERT INTO fruits(name, price, quantity) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, fruit.getName());
            ps.setDouble(2, fruit.getPrice());
            ps.setInt(3, fruit.getQuantity());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Fruit> getAllFruits() {
        List<Fruit> fruits = new ArrayList<>();
        try (Connection conn = DbConnectionUtil.getConnection()) {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM fruits");
            while (rs.next()) {
                fruits.add(new Fruit(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getDouble("price"),
                    rs.getInt("quantity")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return fruits;
    }

    @Override
    public void updateFruit(Fruit fruit) {
        try (Connection conn = DbConnectionUtil.getConnection()) {
            String sql = "UPDATE fruits SET name=?, price=?, quantity=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, fruit.getName());
            ps.setDouble(2, fruit.getPrice());
            ps.setInt(3, fruit.getQuantity());
            ps.setInt(4, fruit.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteFruit(int id) {
        try (Connection conn = DbConnectionUtil.getConnection()) {
            String sql = "DELETE FROM fruits WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public Fruit getFruitById(int id) {
        try (Connection conn = DbConnectionUtil.getConnection()) {
            String sql = "SELECT * FROM fruits WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Fruit(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getDouble("price"),
                    rs.getInt("quantity")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
