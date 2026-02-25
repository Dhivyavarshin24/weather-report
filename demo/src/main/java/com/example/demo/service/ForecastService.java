package com.example.demo.service;

import com.example.demo.model.Forecast;
import com.example.demo.repository.ForecastRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ForecastService {

    private final ForecastRepository repository;

    public ForecastService(ForecastRepository repository) {
        this.repository = repository;
    }

    public List<Forecast> getAll() {
        return repository.findAll();
    }

    public Forecast getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Forecast save(Forecast forecast) {
        return repository.save(forecast);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}