package com.example.myproject.Repository;

import com.example.myproject.Entity.users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<users, Integer> {


    users findByUsername(String username);
}
