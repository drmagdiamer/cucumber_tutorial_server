package com.javaInnovation.cucumber.cucumberTestServer.repository;

import com.javaInnovation.cucumber.cucumberTestServer.model.PersonDao;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonRepo extends ReactiveCrudRepository<PersonDao, Long> {
}
