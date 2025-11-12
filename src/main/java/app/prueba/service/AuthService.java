package app.prueba.service;


import app.prueba.entity.User;

import java.util.Optional;

public interface AuthService {
    User register(String username, String email, String rawPassword);
    Optional<User> login(String usernameOrEmail, String rawPassword);
}