package com.finstack.fincore.repositories;


import com.finstack.fincore.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {
    @Query("""
           SELECT u FROM User u
           WHERE LOWER(u.firstName) LIKE LOWER(CONCAT('%', :search, '%'))
              OR LOWER(u.lastName)  LIKE LOWER(CONCAT('%', :search, '%'))
              OR LOWER(u.email)  LIKE LOWER(CONCAT('%', :search, '%'))
           """)
    List<User> findByFirstNameOrLastName(@Param("search") String search);

    List<User> findByFirstNameContainingIgnoreCase(String name);
}
