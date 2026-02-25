package com.example.demo.controller;

import com.example.demo.model.Forecast;
import com.example.demo.service.ForecastService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/forecast")
public class ForecastController {

    private final ForecastService service;

    public ForecastController(ForecastService service) {
        this.service = service;
    }

    @GetMapping
    public List<Forecast> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Forecast getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Forecast create(@RequestBody Forecast forecast) {
        return service.save(forecast);
    }

    @PutMapping("/{id}")
    public Forecast update(@PathVariable Long id, @RequestBody Forecast forecast) {
        forecast.setId(id);
        return service.save(forecast);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}