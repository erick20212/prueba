package app.prueba.serviceimpl;

import app.prueba.entity.User;
import app.prueba.repository.UserRepository;
import app.prueba.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository users;

    @Override
    public User save(User user) {
        return users.save(user);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<User> findByUsernameOrEmail(String usernameOrEmail) {
        return users.findByUsernameIgnoreCaseOrEmailIgnoreCase(usernameOrEmail, usernameOrEmail);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsUsername(String username) {
        return users.findByUsernameIgnoreCase(username).isPresent();
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsEmail(String email) {
        return users.findByEmailIgnoreCase(email).isPresent();
    }
}