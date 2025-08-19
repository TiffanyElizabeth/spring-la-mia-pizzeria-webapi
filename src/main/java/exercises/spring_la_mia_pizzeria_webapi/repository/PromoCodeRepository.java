package exercises.spring_la_mia_pizzeria_webapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import exercises.spring_la_mia_pizzeria_webapi.model.*;

public interface PromoCodeRepository extends JpaRepository<PromoCode, Integer> {
}
