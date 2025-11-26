package com.example.demo.service;
 
import com.example.demo.model.Person;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import java.util.ArrayList;
import java.util.List;
 
@Service
@SessionScope
public class PersonService {
 
    private List<Person> people;
 
    @PostConstruct
    public void init() {
        people = new ArrayList<>();
 
        Person person1 = new Person();
        person1.setFirstName("Jan");
        person1.setFamilyName("Kowalski");
 
        Person person2 = new Person();
        person2.setFirstName("Wiktoria");
        person2.setFamilyName("Michalik");
 
        people.add(person1);
        people.add(person2);
    }
 
    public List<Person> getPeople() {
        return people;
    }
 
    public Person getPerson(int index) {
        if (index < 0 || index >= people.size()) {
            return null;
        }
        return people.get(index);
    }
 
    public void addPerson(Person person) {
        people.add(person);
    }
 
    public void setPerson(int index, Person person) {
        if (index >= 0 && index < people.size()) {
            people.set(index, person);
        }
    }
 
    public void removePerson(int index) {
        if (index >= 0 && index < people.size()) {
            people.remove(index);
        }
    }
}