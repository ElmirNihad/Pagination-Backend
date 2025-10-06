package org.example.dtest.Controller;

import org.example.dtest.Entity.User;
import org.example.dtest.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "/api")
public class UserController{

    @Autowired
    UserService userService;

    @GetMapping(path = "/all/user")
    public Page<User> getAllUser(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        return userService.getAllUser(PageRequest.of(page, size));
    }

    @PostMapping(path = "/create/user")
    public User createUser(@RequestBody User user) {
        return userService.createUser(user);
    }

    @PutMapping(path = "/update/user/{id}")
    public User updateUser(@PathVariable Long id , @RequestBody User user) {
        return userService.updateUser(id, user);
    }

    @PatchMapping(path = "/update/{id}/fields")
    public User patchUser(@PathVariable Long id, @RequestBody Map<String, Object> fields) {
        return userService.patchUser(id, fields);
    }
}
