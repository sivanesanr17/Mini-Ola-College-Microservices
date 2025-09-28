package com.miniolacollege.User.Service.service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import com.miniolacollege.User.Service.models.User;
import com.miniolacollege.User.Service.repository.UserRepo;

@Service
public class UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    private final UserRepo userRepo;

    public UserService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    public User addUser(User user) {
        logger.info("Adding new user: {}", user.getEmail());
        return userRepo.save(user);
    }

    public boolean deleteUser(long userId) {
        if (userRepo.existsById(userId)) {
            userRepo.deleteById(userId);
            logger.info("Deleted user with id {}", userId);
            return true;
        }
        logger.warn("Attempted to delete non-existing user id {}", userId);
        return false;
    }

    public Optional<User> getUserById(long userId) {
        logger.info("Fetching user with id {}", userId);
        return userRepo.findById(userId);
    }

    public List<User> getAllUsers() {
        logger.info("Fetching all users");
        return userRepo.findAll();
    }
}
