# 🍎 Fruit Market CRUD System (Java + JDBC)

This is a simple **Java-based CRUD application** that simulates a **Fruit Market inventory system**. It follows a modular architecture using **DAO**, **Service**, and **Controller** layers and connects to a **MySQL** database via **JDBC**.

---

## 🧠 Features

- ➕ Add new fruits to the market
- 📋 View all available fruits
- ✏️ Update fruit details
- ❌ Delete fruits by ID
- 📦 Console-based UI

---

## 🛠️ Technologies Used

- **Java SE**
- **MySQL**
- **JDBC (Java Database Connectivity)**
- **Maven/Manual Build**
- **Eclipse/IntelliJ (IDE)**

---

## 📁 Project Structure

src/
└── com
├── controller
│ └── FruitMarketApp.java
├── dao
│ ├── FruitDao.java
│ └── FruitDaoImpl.java
├── model
│ └── Fruit.java
├── service
│ ├── FruitService.java
│ └── FruitServiceImpl.java
├── exceptions
│ └── FruitNotFoundException.java
└── util
└── DbConnectionUtil.java
