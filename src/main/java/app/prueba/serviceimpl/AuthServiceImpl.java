package app.prueba.serviceimpl;

import app.prueba.entity.Role;
import app.prueba.entity.User;
import app.prueba.entity.UserRole;
import app.prueba.repository.UserRoleRepository;
import app.prueba.service.AuthService;
import app.prueba.service.RoleService;
import app.prueba.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthServiceImpl implements AuthService {

    private final UserService userService;
    private final RoleService roleService;
    private final UserRoleRepository userRoleRepo;

    @Override
    public User register(String username, String email, String rawPassword) {
        if (userService.existsUsername(username)) {
            throw new RuntimeException("El username ya existe");
        }
        if (userService.existsEmail(email)) {
            throw new RuntimeException("El email ya existe");
        }

        // Crear usuario
        User u = User.builder()
                .username(username)
                .email(email)
                .password(rawPassword) // SIN cifrar (solo pruebas)
                .build();
        u = userService.save(u);

        // Asegurar rol USER y vincularlo
        Role rUser = roleService.ensure("USER");
        userRoleRepo.save(UserRole.builder().user(u).role(rUser).build());

        return u;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<User> login(String usernameOrEmail, String rawPassword) {
        return userService.findByUsernameOrEmail(usernameOrEmail)
                .filter(u -> u.getPassword().equals(rawPassword));
    }
}