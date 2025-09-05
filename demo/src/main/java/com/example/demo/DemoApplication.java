package com.example.demo;

import com.example.demo.model.Person;
import com.example.demo.repository.PersonRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner demo(PersonRepository repository) {
		return (args) -> {
			// Insertion de données
			repository.save(new Person("Alice", 25));
			repository.save(new Person("Bob", 30));
			repository.save(new Person("Charlie", 28));
			repository.save(new Person("Alice", 40));

			// 🔹 Méthodes héritées de JpaRepository
			System.out.println("Toutes les personnes :");
			repository.findAll().forEach(System.out::println);

			// 🔹 Recherche par ID
			System.out.println("Personne avec id=1 : " + repository.findById(1L).orElse(null));

			// 🔹 Méthode personnalisée : findByName
			System.out.println("Personnes nommées Alice :");
			repository.findByName("Alice").forEach(System.out::println);

			// 🔹 Personnes de plus de 28 ans
			System.out.println("Personnes âgées de plus de 28 ans :");
			repository.findByAgeGreaterThan(28).forEach(System.out::println);

			// 🔹 Personnes avec âge entre 20 et 30
			System.out.println("Personnes entre 20 et 30 ans :");
			repository.findByAgeBetween(20, 30).forEach(System.out::println);

			// 🔹 Nom contenant "li"
			System.out.println("Personnes dont le nom contient 'li' :");
			repository.findByNameContaining("li").forEach(System.out::println);
		};
	}
}
