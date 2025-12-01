package br.com.MarceloGallozio.repository;

import br.com.MarceloGallozio.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository extends JpaRepository<Person, Long> {
}
