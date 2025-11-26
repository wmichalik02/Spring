package com.example.demo.controller;
 
import com.example.demo.service.PersonService;
import com.example.demo.model.Person;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
 
@Controller
public class PersonController {
 
    private final PersonService personService;
 
    public PersonController(PersonService personService) {
        this.personService = personService;
    }
 
    @GetMapping("/people")
    public String getPeople(Model model) {
        model.addAttribute("people", personService.getPeople());
        return "people";
    }
 
    @GetMapping("/people/{index}")
    public String getPerson(@PathVariable int index, Model model) {
        Person person = personService.getPerson(index);
 
        if (person == null) {
            return "error";
        }
 
        model.addAttribute("person", person);
        model.addAttribute("index", index);
 
        return "person";
    }

    @GetMapping("/people/add")
    public String showAddForm(Model model) {
        model.addAttribute("person", new Person());
        return "addPerson";
    }

    @PostMapping("/people/add")
    public String addPerson(@ModelAttribute Person person) {
        personService.addPerson(person);
        return "redirect:/people";
    }
}