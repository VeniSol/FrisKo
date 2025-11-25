package com.example.frisko.Repositories;


import com.example.frisko.Entities.Role;
import com.example.frisko.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    User findByLogin(String login);

    User findById(int id);

    List<User> findByRole(Role role);

}

