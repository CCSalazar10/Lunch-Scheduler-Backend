package com.lunch_scheduler.backend_lunch_scheduler.repositories;

import com.lunch_scheduler.backend_lunch_scheduler.entities.LunchRegistration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface LunchRegistrationRepository extends JpaRepository<LunchRegistration, Long> {
    List<LunchRegistration> findByWeekDate(LocalDate weekDate);
}