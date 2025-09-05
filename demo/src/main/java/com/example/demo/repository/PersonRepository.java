package com.example.demo.repository;

import com.example.demo.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {

    // Méthodes de recherche personnalisées (Spring Data JPA les génère automatiquement)
    List<Person> findByName(String name);

    List<Person> findByAgeGreaterThan(int age);

    List<Person> findByAgeBetween(int min, int max);

    List<Person> findByNameContaining(String keyword);
}