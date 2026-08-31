package com.matheusmendes.atleticahub.service;

import com.matheusmendes.atleticahub.entity.Organizer;
import com.matheusmendes.atleticahub.entity.Role;
import com.matheusmendes.atleticahub.repository.RoleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleService {


    private final RoleRepository repository;


    public RoleService(RoleRepository repository) {
        this.repository = repository;
    }

    public void saveRole(Role role){
        repository.saveAndFlush(role);
    }

    public Role findById(Integer id){
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Role não encontrado"));
    }

    public List<Role> findAllRoles(){
        return repository.findAll();
    }

    public void deleteRoleById(Integer id){
        repository.deleteById(id);
    }

    public void updateRoleById(Integer id, Role role) {
     Role roleentity = repository.findById(id).orElseThrow(() -> new RuntimeException("Role nao encontrado"));

     Role roleUpdate = Role.builder()
             .id(id)
             .title(role.getTitle() != null ? role.getTitle() : roleentity.getTitle())
             .description(role.getDescription() != null ? role.getDescription() : roleentity.getDescription())
             .organizer(role.getOrganizer() != null ? role.getOrganizer() : roleentity.getOrganizer())
             .local(role.getLocal() != null ? role.getLocal() : roleentity.getLocal())
             .type(role.getType() != null ? role.getType() : roleentity.getType())
             .dateTime(role.getDateTime() != null ? role.getDateTime() : roleentity.getDateTime()).build();

     repository.saveAndFlush(roleUpdate);
    }


}
