package ru.netology.controller;

import ru.netology.entity.Person;
import ru.netology.service.PersonService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/persons")
public class PersonController {

    private final PersonService service;

    public PersonController(PersonService service) {
        this.service = service;
    }

    @GetMapping("/city/{city}")
    public List<Person> getPersonsByCity(@PathVariable String city) {
        return service.getPersonsByCity(city);
    }

    @GetMapping("/age/less-than/{age}")
    public List<Person> getPersonsYoungerThan(@PathVariable int age) {
        return service.getPersonsYoungerThan(age);
    }

    @GetMapping("/name-surname")
    public ResponseEntity<Person> getPersonByNameAndSurname(@RequestParam String name, @RequestParam String surname) {
        Optional<Person> personOpt = service.findPersonByNameAndSurname(name, surname);
        return personOpt.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}