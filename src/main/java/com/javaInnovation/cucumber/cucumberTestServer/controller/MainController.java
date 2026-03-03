package com.javaInnovation.cucumber.cucumberTestServer.controller;

import com.javaInnovation.cucumber.cucumberTestServer.model.Person;
import com.javaInnovation.cucumber.cucumberTestServer.service.definition.PersonService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@Log4j2
@RestController
@RequestMapping("/public")
public class MainController {

    @Autowired
    PersonService personService;

    @GetMapping(value = {"/", ""})
    public Mono<String> root() {
        // Return a simple string
        return Mono.just("Public Root endpoint reached!");
    }

    @PostMapping(value = {"/create", "/create/"})
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Person> createAuction(@RequestBody Person person){
        return personService.createPerson(person);
    }


}
