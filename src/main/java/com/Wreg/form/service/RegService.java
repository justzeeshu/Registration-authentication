package com.Wreg.form.service;

import com.Wreg.form.dao.People;
import com.Wreg.form.repository.UserRepo;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class RegService {
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;



    public RegService(UserRepo userRepo,PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        ;
    }


    public People register(People people) {
        if (userRepo.existsByEmail(people.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        people.setPassword(passwordEncoder.encode(people.getPassword()));
        return userRepo.save(people);
    }
}
