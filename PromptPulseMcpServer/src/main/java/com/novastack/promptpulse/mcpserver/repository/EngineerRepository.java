
package com.novastack.promptpulse.mcpserver.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.novastack.promptpulse.mcpserver.model.Engineer;

public interface EngineerRepository extends JpaRepository<Engineer, Long> {

    Optional<Engineer> findByFullNameIgnoreCase(String fullName);

    @Query("SELECT e FROM Engineer e WHERE LOWER(e.fullName) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Engineer> searchByName(@Param("name") String name);
}
