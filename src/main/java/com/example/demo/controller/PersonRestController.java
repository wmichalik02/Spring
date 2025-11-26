package com.example.demo.controller;

import com.example.demo.model.Person;
import com.example.demo.service.PersonService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/people")
public class PersonRestController {

    private final PersonService personService;

    public PersonRestController(PersonService personService) {
        this.personService = personService;
    }

    
    @GetMapping
    public List<Person> getPeople() {
        return personService.getPeople();
    }

    
    @GetMapping("/{index}")
    public ResponseEntity<Person> getPerson(@PathVariable int index) {
        Person person = personService.getPerson(index);

        if (person == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(person);
    }

    
    @PostMapping
    public ResponseEntity<Person> addPerson(@RequestBody Person person) {
        personService.addPerson(person);
        return ResponseEntity.status(HttpStatus.CREATED).body(person);
    }

    
    @PutMapping("/{index}")
    public ResponseEntity<Person> updatePerson(@PathVariable int index,
                                               @RequestBody Person person) {

        if (personService.getPerson(index) == null) {
            return ResponseEntity.notFound().build();
        }

        personService.setPerson(index, person);
        return ResponseEntity.ok(person);
    }

    
    @DeleteMapping("/{index}")
    public ResponseEntity<Void> deletePerson(@PathVariable int index) {

        if (personService.getPerson(index) == null) {
            return ResponseEntity.notFound().build();
        }

        personService.removePerson(index);
        return ResponseEntity.noContent().build();
    }
}
