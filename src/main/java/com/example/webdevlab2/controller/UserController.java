package com.example.webdevlab2.controller;

import com.example.webdevlab2.dao.UserDao;
import com.example.webdevlab2.model.User;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserDao userDao;

    public UserController(UserDao userDao) {
        this.userDao = userDao;
    }

    @PostMapping
    public String create(@RequestBody User user) {
        userDao.save(user);
        return "User saved!";
    }

    @GetMapping("/{id}")
    public Optional<User> get(@PathVariable Long id) {
        return userDao.findById(id);
    }

    @GetMapping
    public List<User> getAll() {
        return userDao.findAll();
    }

    @PutMapping
    public String update(@RequestBody User user) {
        userDao.update(user);
        return "User updated!";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        userDao.delete(id);
        return "User deleted!";
    }
}
