package com.tchenn.test.service;

import com.tchenn.test.model.Personne;
import com.tchenn.test.repository.PersonneRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class PersonneService
{
    @Autowired
    private PersonneRepository personneRepository;

    public List<Personne> getPersonne()
    {
        return personneRepository.findAll();
    }


    public Optional<Personne> getPersonne(Long id){

        return personneRepository.findById(id);
    }

    public Personne creerPersonne(Personne personne){
        /*


        traitement
         */
       return personneRepository.save(personne);
    }

    public Personne updatePersone(Long id, Personne personne){

        /*
        traitement  ici
         */
        return personneRepository.save(personne);
}
    public boolean deletePersonne(Long id){
        /*
        traitement avant le retour
         */
        personneRepository.deleteById(id);
        return true;
    }

}
