package ru.netology.entity;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;

@Entity

@Setter
@Getter


@Table(name = "persons")

public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "person_id")
    private Long id;

    private String name;
    private String surname;
    private int age;
    private String city;

    public Person() {}

    public Person(String name, String surname, int age, String city) {
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.city = city;
    }

}