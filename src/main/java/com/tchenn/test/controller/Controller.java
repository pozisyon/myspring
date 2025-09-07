package com.tchenn.test.controller;

import com.tchenn.test.model.Personne;
import com.tchenn.test.service.PersonneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/personnes")
public class Controller {

    @Autowired
    public  PersonneService personneService;

    @GetMapping
    public List<Personne> getPersonnes(){
        return personneService.getPersonne();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Personne> getPersonne(Long id){
        Optional<Personne> personne = personneService.getPersonne(id);
        return personne.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    @PutMapping("/{id}")
    public ResponseEntity<Personne> updatePersonne(@PathVariable Long id, @RequestBody com.tchenn.test.model.Personne personneDetail){
        Personne personne = personneService.updatePersone(id, personneDetail);
        if(personne!=null){
            return ResponseEntity.ok(personne);
        }
        else {
            return ResponseEntity.notFound().build();
        }

    }
}
