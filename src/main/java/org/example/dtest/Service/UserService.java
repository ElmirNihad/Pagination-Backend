package org.example.dtest.Service;

import org.example.dtest.Entity.User;
import org.example.dtest.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    public Page<User> getAllUser(Pageable pageable) {
        return userRepository.findAll(pageable);
    }

    public User createUser(User user) {
        userRepository.save(user);
        return user;
    }

    public User updateUser(Long id, User user) {
        Optional<User> optionalUser = userRepository.findById(id);
        if (optionalUser.isPresent()) {
            User existingUser = optionalUser.get();
            existingUser.setFullname(user.getFullname());
            existingUser.setEmail(user.getEmail());
            existingUser.setSalary(user.getSalary());
            return userRepository.save(existingUser);
        }
        return null;
    }

    public User patchUser(Long id, Map<String, Object> fields) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        fields.forEach((key, value) -> {
            switch (key) {
                case "fullname" -> existingUser.setFullname((String) value);
                case "email" -> existingUser.setEmail((String) value);
                case "salary" -> existingUser.setSalary((Integer) value);
                default -> throw new IllegalArgumentException("Invalid field: " + key);
            }
        });

        return userRepository.save(existingUser);
    }


}
