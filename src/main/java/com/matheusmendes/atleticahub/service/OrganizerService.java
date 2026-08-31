package com.matheusmendes.atleticahub.service;

import com.matheusmendes.atleticahub.entity.Organizer;
import com.matheusmendes.atleticahub.repository.OrganizerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrganizerService {


    private final OrganizerRepository repository;


    public OrganizerService(OrganizerRepository repository) {
        this.repository = repository;
    }

    public List<Organizer> findAllOrganizers(){
       return repository.findAll();
    }

    public void saveOrganizer(Organizer organizer){
        repository.saveAndFlush(organizer);
    }

    public Organizer findById(Integer id){
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Organizer não encontrado"));
    }


    public void deleteOrganizerById(Integer id){
        repository.deleteById(id);
    }

    public void updateOrganizerById(Integer id, Organizer organizer) {
     Organizer organizerentity = repository.findById(id).orElseThrow(() -> new RuntimeException("Organizer nao encontrado"));

     Organizer organizerUpdate = organizer.builder()
             .id(id)
             .name(organizer.getName() != null ? organizer.getName() : organizerentity.getName())
             .atletica(organizer.getAtletica() != null ? organizer.getAtletica() : organizerentity.getAtletica())
             .email(organizer.getEmail() != null ? organizer.getEmail() : organizerentity.getEmail())
            .build();

     repository.saveAndFlush(organizerUpdate);
    }


}
