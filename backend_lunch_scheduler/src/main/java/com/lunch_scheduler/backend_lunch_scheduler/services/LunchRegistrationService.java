package com.lunch_scheduler.backend_lunch_scheduler.services;

import com.lunch_scheduler.backend_lunch_scheduler.entities.LunchRegistration;
import com.lunch_scheduler.backend_lunch_scheduler.repositories.LunchRegistrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class LunchRegistrationService {

    @Autowired
    private LunchRegistrationRepository repository;

    public LunchRegistration saveRegistration(LunchRegistration registration) {
        LocalDate limitDate = LocalDate.now().plusMonths(1);

        if (registration.getWeekDate().isAfter(limitDate)) {
            throw new RuntimeException("No puedes registrar almuerzos con más de un mes de anticipación.");
        }

        if (registration.getWeekDate().isBefore(LocalDate.now())) {
            throw new RuntimeException("No puedes registrar almuerzos para fechas pasadas.");
        }

        return repository.save(registration);
    }

    public List<LunchRegistration> getAllRegistrations() {
        return repository.findAll();
    }

    public List<LunchRegistration> getRegistrations(LocalDate date) {
        if (date != null) {
            return repository.findByWeekDate(date);
        }
        return repository.findAll();
    }

    public String exportToCSV(LocalDate date) {
        List<LunchRegistration> registrations = getRegistrations(date);
        StringBuilder csv = new StringBuilder();

        csv.append("ID,Nombre,Fecha de Almuerzo,Registrado El\n");

        for (LunchRegistration reg : registrations) {
            csv.append(reg.getId()).append(",")
                    .append(reg.getName()).append(",")
                    .append(reg.getWeekDate()).append(",")
                    .append(reg.getCreatedAt()).append("\n");
        }
        return csv.toString();}
    }