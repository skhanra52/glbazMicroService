package com.gl.gloBazaar.user.service;

import com.gl.gloBazaar.user.entity.User;
import com.gl.gloBazaar.user.exception.UserDeletionException;
import com.gl.gloBazaar.user.exception.UserNotFoundException;
import com.gl.gloBazaar.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User createUser(User user){
        return userRepository.save(user);
    }

    public User getUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));
    }

    public void deleteUser(Long userId) {
        Optional<User> userOptional = userRepository.findById(userId);

        if (userOptional.isEmpty()) {
            throw new UserNotFoundException(userId);
        }

        try {
            userRepository.deleteById(userId);
        } catch (Exception e) {
            throw new UserDeletionException(userId);
        }
    }

}
