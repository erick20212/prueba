package app.prueba.service;



import app.prueba.entity.Role;

import java.util.Optional;

public interface RoleService {
    Role ensure(String name);              // crea si no existe
    Optional<Role> findByName(String name);
}