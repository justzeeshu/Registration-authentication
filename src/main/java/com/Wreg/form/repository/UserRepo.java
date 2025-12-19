package com.Wreg.form.repository;

import com.Wreg.form.dao.People;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepo extends JpaRepository<People,Long> {

    boolean existsByEmail(String email);
}
