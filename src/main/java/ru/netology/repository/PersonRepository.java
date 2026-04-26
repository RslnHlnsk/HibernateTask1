package ru.netology.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import ru.netology.entity.Person;

import java.util.List;
import java.util.Optional;

@EnableJpaRepositories
public interface PersonRepository extends JpaRepository<Person, Long> {

    // поиск по городу
    List<Person> findByCity(String city);

    // поиск младше чем и отсортированных по возрастанию
    List<Person> findByAgeLessThanOrderByAgeAsc(int age);

    // поиск по имени и фамилии
    Optional<Person> findByNameAndSurname(String name, String surname);
}