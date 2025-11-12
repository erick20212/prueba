package app.prueba.controller;

import app.prueba.entity.Role;
import app.prueba.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/roles")
@RequiredArgsConstructor
public class RoleController {

    private final RoleRepository roles;

    @GetMapping
    public List<Role> getAll() {
        return roles.findAll();
    }

    @PostMapping
    public ResponseEntity<Role> create(@RequestBody Role role) {
        return ResponseEntity.ok(roles.save(role));
    }
}