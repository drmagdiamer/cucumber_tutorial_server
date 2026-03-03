package com.javaInnovation.cucumber.cucumberTestServer.service.implementation;

import com.javaInnovation.cucumber.cucumberTestServer.model.Person;
import com.javaInnovation.cucumber.cucumberTestServer.model.PersonDao;
import com.javaInnovation.cucumber.cucumberTestServer.repository.PersonRepo;
import com.javaInnovation.cucumber.cucumberTestServer.service.definition.PersonService;
import lombok.Getter;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@Log4j2
@Getter
public class PersonServiceImpl implements PersonService {

    @Autowired
    PersonRepo repo;

    @Autowired private R2dbcEntityTemplate template;

    @Override
    public Mono<Person> createPerson(Person pojo) {
        if (pojo == null) {
            log.error("Carrier is null");
            return Mono.empty();
        }
        PersonDao dao = new PersonDao(pojo);
        return template
                .insert(PersonDao.class)
                .using(dao)
                .doOnSuccess(person -> {log.info("Person created {}", person);})
                .map(Person::new)
                .doOnSuccess(
                        result -> {
                            log.debug("Person saved successfully {}", result);
                        })
                .doOnError(
                        ex -> {
                            log.error("Error retrieving Person   {} error {}", pojo, ex.getMessage());
                        })
                .switchIfEmpty(
                        Mono.defer(
                                () -> {
                                    log.debug("Person creation failed {}", pojo);
                                    return Mono.empty();
                                }));
    }
}
