package com.example.nayepankh.repo;

import com.example.nayepankh.model.Volunteer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VolunteerRepository extends JpaRepository<Volunteer, Long> {
    List<Volunteer> findByFullNameContainingIgnoreCaseOrCityContainingIgnoreCaseOrSkillAreaContainingIgnoreCase(
            String fullName, String city, String skillArea);
}
