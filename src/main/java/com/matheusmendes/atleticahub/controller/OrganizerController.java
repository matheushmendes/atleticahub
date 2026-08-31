package com.matheusmendes.atleticahub.controller;

import com.matheusmendes.atleticahub.entity.Organizer;
import com.matheusmendes.atleticahub.entity.Role;
import com.matheusmendes.atleticahub.service.OrganizerService;
import com.matheusmendes.atleticahub.service.RoleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/organizer")
public class OrganizerController {


    private final OrganizerService organizerService;

    public OrganizerController(OrganizerService organizerService) {
        this.organizerService = organizerService;
    }


    @PostMapping
    public void create(@RequestBody Organizer organizer){
        organizerService.saveOrganizer(organizer);
    }

    @GetMapping
    public List<Organizer> findAllOrganizer(){
        return organizerService.findAllOrganizers();
    }

    @GetMapping("/{id}")
    public Organizer findById(@PathVariable Integer id){
        return organizerService.findById(id);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable Integer id, @RequestBody Organizer organizer){
        organizerService.updateOrganizerById(id, organizer);
    }


    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Integer id) {
        organizerService.deleteOrganizerById(id);
    }




}
