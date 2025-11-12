package app.prueba.controller;

import app.prueba.entity.User;
import app.prueba.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository users;

    @GetMapping
    public List<User> getAll() {
        return users.findAll();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        if (!users.existsById(id))
            return ResponseEntity.notFound().build();

        users.deleteById(id);
        return ResponseEntity.ok("Usuario eliminado");
    }
}