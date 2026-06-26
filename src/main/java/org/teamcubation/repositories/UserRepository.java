package org.teamcubation.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.teamcubation.entities.User;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {

    List<User> findByName (String nome);
    List<User> findByIdGreaterThan(int id);
}
