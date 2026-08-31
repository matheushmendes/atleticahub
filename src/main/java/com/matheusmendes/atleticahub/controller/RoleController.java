package com.matheusmendes.atleticahub.controller;

import com.matheusmendes.atleticahub.entity.Role;
import com.matheusmendes.atleticahub.service.RoleService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/roles")
public class RoleController {


    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }


    @PostMapping
    public void create(@RequestBody Role role){
        roleService.saveRole(role);
    }


    @GetMapping("/next")
    public List<Role> findAllRoles(){
        return roleService.findAllRoles().stream().filter(role -> role.getDateTime().isAfter(LocalDateTime.now())).toList();
    }

    @GetMapping("/{id}")
    public Role findById(@PathVariable Integer id){
        return roleService.findById(id);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable Integer id, @RequestBody Role role){
        roleService.updateRoleById(id, role);
    }


    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Integer id) {
    roleService.deleteRoleById(id);
    }




}
