package com.example.demo.controller;

import com.example.demo.Person;
import com.example.demo.PersonRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PersonController {
    @Autowired
    private PersonRepo personRepo;// Inject the repository Dependency Interface

    @PostMapping("/addPerson")
    public ResponseEntity<Person> createPerson(@RequestBody Person person) {
        // Logic to add a person
        Person response = personRepo.save(person);// Save the person entity to the database
        return ResponseEntity.ok(response);// Return the saved person entity as the response
    }

    @PostMapping("/addList")
    public List<Person> addList(@RequestBody List<Person> personList) {
        // Logic to fetch persons
        List<Person> response = personRepo.saveAll(personList); // Save the list of person entities to the database
        return response; // Return the list of saved person entities as the response
    }


    @GetMapping("/fetchAll")
    public List<Person> getAllPerson() {
        // Logic to fetch all persons
        List<Person> personList = personRepo.findAll(); // Retrieve all person entities from the database
        return personList;
        // Return the list of persons as the response
    }

    @GetMapping("/fetchById/{id}")
    public Person getPersonById(@PathVariable Long id) {
        // Logic to fetch person by id
        Person person = personRepo.findById(id).orElse(null); // Retrieve the person entity by id from the database
        return person; // Return the person entity as the response

    }



}
