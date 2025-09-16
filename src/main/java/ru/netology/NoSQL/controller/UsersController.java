package ru.netology.NoSQL.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.netology.NoSQL.service.UsersService;
import ru.netology.NoSQL.user.User;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/users")
public class UsersController {
    private final UsersService usersService;

    @GetMapping
    public List<User> getUsers() {
        return usersService.getAll();
    }

    @GetMapping("{id}")
    public User getByID(@PathVariable String id) {
        return usersService.getByID(id);
    }

    @PostMapping
    public User addUser(@Valid @RequestBody User user) {
        return usersService.addUser(user);
    }

    @PutMapping
    public User updateUser(@Valid @RequestBody User user) {
        return usersService.updateUser(user);
    }

    @DeleteMapping("{id}")
    public void deleteUser(@PathVariable String id) {
        usersService.deleteUser(id);
    }
}
