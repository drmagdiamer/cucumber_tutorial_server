package com.javaInnovation.cucumber.cucumberTestServer.model;


import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import lombok.*;

import static com.javaInnovation.cucumber.cucumberTestServer.config.GsonConfig.GSON;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Table("person")
public class PersonDao {
    @Id
    private Long id;
    private String name;
    private String address;

    public PersonDao(Person person) {
        this.id = person.getId();
        this.name = person.getName();
        this.address = person.getAddress();
    }

    @Override
    public String toString() {
        return GSON.toJson(this);
    }
}
