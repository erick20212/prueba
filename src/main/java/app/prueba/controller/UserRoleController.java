package app.prueba.controller;

import app.prueba.entity.UserRole;
import app.prueba.repository.UserRoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user-roles")
@RequiredArgsConstructor
public class UserRoleController {

    private final UserRoleRepository userRoles;

    @GetMapping
    public List<UserRole> getAll() {
        return userRoles.findAll();
    }

    @PostMapping
    public ResponseEntity<UserRole> create(@RequestBody UserRole userRole) {
        return ResponseEntity.ok(userRoles.save(userRole));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        if (!userRoles.existsById(id))
            return ResponseEntity.notFound().build();

        userRoles.deleteById(id);
        return ResponseEntity.ok("Relación eliminada");
    }
}