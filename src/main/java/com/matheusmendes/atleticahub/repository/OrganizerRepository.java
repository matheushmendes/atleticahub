package com.matheusmendes.atleticahub.repository;

import com.matheusmendes.atleticahub.entity.Organizer;
import com.matheusmendes.atleticahub.entity.Role;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OrganizerRepository extends JpaRepository<Organizer, Integer> {

   Optional<Organizer> findOrganizerById(Integer id);


   @Transactional
    void deleteById(Integer id);



}
