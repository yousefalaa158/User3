package com.example.User3;

import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepo extends JpaRepository< User3, Integer> {

    Optional<User3> findbyuusername( String name);
     List <User3> findByIsDeletedFalse();
}


