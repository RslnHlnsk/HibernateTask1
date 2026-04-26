package ru.netology;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
//import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "ru.netology.repository")
@EntityScan(basePackages = "ru.netology.entity")
public class HibernateTask1Application {

    public static void main(String[] args) {
        SpringApplication.run(HibernateTask1Application.class, args);
    }

}
