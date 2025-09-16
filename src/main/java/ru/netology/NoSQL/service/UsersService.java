package ru.netology.NoSQL.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.netology.NoSQL.repository.UsersRepository;
import ru.netology.NoSQL.user.User;

import java.util.List;

@RequiredArgsConstructor
@Service
public class UsersService {
    private final UsersRepository userRepository;

    public List<User> getAll() {
        return userRepository.findAll();
    }

    public User getByID(String id) {
        return userRepository.findById(id).orElse(null);
    }

    public User addUser(User user) {
        return userRepository.save(user);
    }

    public User updateUser(User user) {
        return userRepository.save(user);
    }

    public void deleteUser(String id) {
        userRepository.deleteById(id);
    }
}
