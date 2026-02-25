package com.example.demo.model;

import jakarta.persistence.*;

@Entity
public class Forecast {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String city;
    private String condition;
    private double temperature;

    public Forecast() {}

    public Forecast(String city, String condition, double temperature) {
        this.city = city;
        this.condition = condition;
        this.temperature = temperature;
    }

    public Long getId() { return id; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }

    public double getTemperature() { return temperature; }
    public void setTemperature(double temperature) { this.temperature = temperature; }

    public void setId(Long id2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setId'");
    }

    public void setId(Long id) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}