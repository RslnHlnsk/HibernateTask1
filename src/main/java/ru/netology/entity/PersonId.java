package ru.netology.entity;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import javax.persistence.Embeddable;
import java.util.Objects;

@Setter
@Getter
@Embeddable
public class PersonId implements Serializable {

    private Long personId;

    public PersonId() {}

    public PersonId(Long personId) {
        this.personId = personId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PersonId personId1)) return false;
        return Objects.equals(personId, personId1.personId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(personId);
    }
}