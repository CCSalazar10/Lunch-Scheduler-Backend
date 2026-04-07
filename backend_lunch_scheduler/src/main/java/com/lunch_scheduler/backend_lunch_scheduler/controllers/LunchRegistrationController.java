package com.lunch_scheduler.backend_lunch_scheduler.controllers;

import com.lunch_scheduler.backend_lunch_scheduler.entities.LunchRegistration;
import com.lunch_scheduler.backend_lunch_scheduler.repositories.LunchRegistrationRepository;
import com.lunch_scheduler.backend_lunch_scheduler.services.LunchRegistrationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/registros")
@CrossOrigin(origins = "*")
public class LunchRegistrationController {

    @Autowired
    private LunchRegistrationService service;
    private LunchRegistrationRepository repository;

    public LunchRegistrationController(LunchRegistrationRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<LunchRegistration> create(
            @Valid @RequestBody LunchRegistration registration) {
        return ResponseEntity.ok(service.saveRegistration(registration));
    }

    @GetMapping
    public ResponseEntity<List<LunchRegistration>> getAll(
            @RequestParam(required = false)
            @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE)
            LocalDate date) {
        return ResponseEntity.ok(service.getRegistrations(date));
    }

    @GetMapping("/export")
    public ResponseEntity<String> exportCsv(
            @RequestParam(required = false)
            @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE)
            LocalDate date) {

        String csvData = service.exportToCSV(date);

        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=reporte_almuerzos.csv")
                .header("Content-Type", "text/csv")
                .body(csvData);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<LunchRegistration> actualizar(@PathVariable Long id, @RequestBody LunchRegistration registroActualizado) {
        return repository.findById(id)
                .map(registro -> {
                    registro.setName(registroActualizado.getName());
                    registro.setWeekDate(registroActualizado.getWeekDate());
                    registro.setDietaryRestrictions(registroActualizado.getDietaryRestrictions());
                    LunchRegistration guardado = repository.save(registro);
                    return ResponseEntity.ok(guardado);
                })
                .orElse(ResponseEntity.notFound().build());
    }

}