package org.example.cadveiculos;

public class Vehicle {
    private int id;
    private String model;
    private String brand;
    private int year;
    private String color;
    private double price;
    private int mileage;
    private String status; // "disponível" or "indisponível"

    public Vehicle() {}

    public Vehicle(int id, String model, String brand, int year, String color, double price, int mileage, String status) {
        this.id = id;
        this.model = model;
        this.brand = brand;
        this.year = year;
        this.color = color;
        this.price = price;
        this.mileage = mileage;
        this.status = status;
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getMileage() { return mileage; }
    public void setMileage(int mileage) { this.mileage = mileage; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
