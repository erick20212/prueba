package app.prueba.service;

import app.prueba.entity.User;

import java.util.Optional;

public interface UserService {
    User save(User user);
    Optional<User> findByUsernameOrEmail(String usernameOrEmail);
    boolean existsUsername(String username);
    boolean existsEmail(String email);
}