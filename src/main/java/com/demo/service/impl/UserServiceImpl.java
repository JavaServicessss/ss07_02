package com.demo.service.impl;

import com.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    public String getUserById(Long id) {
        try {
            // The simulation of a heavy task takes
            // 1 second (1000 milliseconds) to process.
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return "User information with ID: " + id;
    }
    @Override
    public void deleteUser(Long id) {
        System.out.println("MAIN LOGIC: The user with ID "
                + id + " has been removed from the database.");
    }
}
