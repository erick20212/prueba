package app.prueba.serviceimpl;

import app.prueba.entity.Role;
import app.prueba.repository.RoleRepository;
import app.prueba.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roles;

    @Override
    public Role ensure(String name) {
        return roles.findByName(name)
                .orElseGet(() -> roles.save(Role.builder().name(name).build()));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Role> findByName(String name) {
        return roles.findByName(name);
    }
}