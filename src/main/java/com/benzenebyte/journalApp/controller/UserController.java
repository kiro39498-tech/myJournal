package com.benzenebyte.journalApp.controller;


import com.benzenebyte.journalApp.api.response.WeatherResponse;
import com.benzenebyte.journalApp.entity.User;
import com.benzenebyte.journalApp.service.UserService;
import com.benzenebyte.journalApp.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private WeatherService weatherService;

    @GetMapping
    public ResponseEntity<?> getAll() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        String greeting = "";
        WeatherResponse weatherResponse = weatherService.getMyWeather("Visakhapatnam");
        if(weatherResponse != null) {
            greeting = "Weather feels like " +weatherResponse.getCurrent().getFeelslike();
        }
        return new ResponseEntity<>("Hi " + userName + greeting, HttpStatus.OK);
    }

    @PutMapping
    public ResponseEntity<?> updateJournalById(@RequestBody User user) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        User old = userService.findByUserName(userName);
        if(old != null) {
            old.setPassword(user.getPassword());
            userService.saveNewEntry(old);
        }

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping
    public ResponseEntity<?> deleteUserById() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}