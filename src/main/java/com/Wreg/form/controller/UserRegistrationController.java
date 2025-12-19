package com.Wreg.form.controller;

import com.Wreg.form.dao.People;
import com.Wreg.form.service.RegService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "http://localhost:5173")
public class UserRegistrationController {

    private final RegService regService;

    public UserRegistrationController(RegService regService){
        this.regService=regService;
    }

    @PostMapping("/register")
    public People registerUser(@RequestBody People people) {
        System.out.println("Received user: " + people.getEmail());
        return regService.register(people) ;
    }

}
