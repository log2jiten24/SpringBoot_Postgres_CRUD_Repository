package com.example.demo.controller;

import com.example.demo.model.Person;
import com.example.demo.repository.PersonRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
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

    @GetMapping("/getMaxMark")
    public Long getMaxMark() {
        // Logic to fetch max mark
        return personRepo.getMaxMark();
    }

    @GetMapping("/getMinMark")
    public Long getMinMark() {
        // Logic to fetch min mark
        return personRepo.getMinMark();
    }

    @GetMapping("/getAvgMark")
    public Double getAvgMark() {
        // Logic to fetch avg mark
        return personRepo.getAvgMark();
    }

    @GetMapping("/sortByName")
    public List<Person> sortByName() {
        // Logic to fetch persons sorted by name
        List<Person> personList = personRepo.findAll(); // Retrieve all person entities from the database
        personList.sort((p1, p2) -> p1.getName().compareToIgnoreCase(p2.getName())); // Sort the list by name
        return personList; // Return the sorted list of persons as the response
    }

    @GetMapping("/sortByMark")
    public List<Person> sortByMark(@RequestParam String sortDir, @RequestParam String sortBy) {
        Sort.Direction direction = sortDir.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        return personRepo.findAll(Sort.by(direction, sortBy));
    }





    @PutMapping("/updatePerson/{id}")
    public ResponseEntity<Person> updatePerson(@PathVariable Long id, @RequestBody Person personDetails) {
        return personRepo.findById(id)
            .map(person -> {
                person.setName(personDetails.getName());
                person.setEmail(personDetails.getEmail());
                Person updatedPerson = personRepo.save(person);
                return ResponseEntity.ok(updatedPerson);
            })
            .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/deletePerson/{id}")
    public void deletePerson(@PathVariable Long id) {
        // Logic to delete person by id
        personRepo.deleteById(id);
    }


}
