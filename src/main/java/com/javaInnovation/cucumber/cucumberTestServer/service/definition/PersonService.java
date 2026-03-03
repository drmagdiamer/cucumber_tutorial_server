package com.javaInnovation.cucumber.cucumberTestServer.service.definition;

import com.javaInnovation.cucumber.cucumberTestServer.model.Person;
import com.javaInnovation.cucumber.cucumberTestServer.model.PersonDao;
import reactor.core.publisher.Mono;

public interface PersonService {
    Mono<Person> createPerson(Person personDao);
}
