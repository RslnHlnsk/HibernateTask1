package ru.netology.entity;

import java.io.Serializable;
import jakarta.persistence.Embeddable;
import java.util.Objects;

@Embeddable
public class PersonId implements Serializable {

    private Long personId;

    public PersonId() {}

    public PersonId(Long personId) {
        this.personId = personId;
    }

    public Long getPersonId() {
        return personId;
    }

    public void setPersonId(Long personId) {
        this.personId = personId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PersonId)) return false;
        PersonId personId1 = (PersonId) o;
        return Objects.equals(personId, personId1.personId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(personId);
    }
}