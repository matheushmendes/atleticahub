package com.matheusmendes.atleticahub.repository;

import com.matheusmendes.atleticahub.entity.Role;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Integer> {

   Optional<Role> findRoleById(Integer id);


   @Transactional
    void deleteById(Integer id);



}
