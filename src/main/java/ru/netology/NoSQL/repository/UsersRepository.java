package ru.netology.NoSQL.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import ru.netology.NoSQL.user.User;

@Repository
public interface UsersRepository extends MongoRepository<User, String> {
}
