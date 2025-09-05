package com.example.demo.controller;

import com.example.demo.model.Person;
import com.example.demo.repository.PersonRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/persons")
public class PersonController {

    private final PersonRepository repository;

    public PersonController(PersonRepository repository) {
        this.repository = repository;
    }

    // Liste toutes les personnes
    @GetMapping
    public String listPersons(Model model) {
        model.addAttribute("persons", repository.findAll());
        return "/persons"; // retourne le template persons.html
    }

    // Formulaire pour ajouter une personne
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("person", new Person());
        return "create-person"; // template create-person.html
    }

    // Sauvegarde d'une nouvelle personne
    @PostMapping
    public String createPerson(@ModelAttribute Person person) {
        repository.save(person);
        return "redirect:/persons";
    }
}
