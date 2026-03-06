package com.tashmatov.petproject.tgbot.springbot.bot.model.repo;

import com.tashmatov.petproject.tgbot.springbot.bot.model.Promocode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.ListCrudRepository;

import java.util.Optional;

public interface PromocodeRepository extends JpaRepository<Promocode, Long> {

    @Query(value = """
        SELECT * FROM promocode 
        WHERE is_activated = false 
        ORDER BY RANDOM() 
        LIMIT 1 
        FOR UPDATE
        """,
            nativeQuery = true)
    Optional<Promocode> findRandomUnusedPromo();
}
