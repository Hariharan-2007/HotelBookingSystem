package com.project.service;

import com.project.model.User;
import com.project.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

   
     // Saves a new user to the database.
     
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    
    //  Retrieves all users from the database.
 
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

   
   //   Retrieves a user by their unique ID.
     
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    // Updates an existing user's details.
    public User updateUser(Long id, User updatedUser) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setFullName(updatedUser.getFullName());
        user.setEmail(updatedUser.getEmail());
        user.setPassword(updatedUser.getPassword());
        user.setPhoneNumber(updatedUser.getPhoneNumber());

        return userRepository.save(user);
    }

    
     // Deletes a user from the database using their ID.
    
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}