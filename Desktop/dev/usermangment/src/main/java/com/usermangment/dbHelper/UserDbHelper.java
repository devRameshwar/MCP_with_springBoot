package com.usermangment.dbHelper;

import com.usermangment.entity.User;
import com.usermangment.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

@Component
public class UserDbHelper {

    @Autowired
    private UserRepository userRepository;

    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email, false);
    }

    public User saveUser(User user) {
        return userRepository.save(user);
    }

    public Optional<List<User>> getAllUsers() {
        return userRepository.findAllUser(false);
    }

    public Optional<User> findById(String userId) {
        return userRepository.findByIdUser(userId, false);
    }

    public int update(User user) {
        return userRepository.update(user.getUserName(), user.getEmail(), user.getUserId(), user.isDeleted());
    }

    public int delete(User user) {
        return userRepository.delete(user.getUserId(), user.isDeleted());
    }

}
