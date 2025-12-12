package br.com.depaula.fullstack_backend.controller;

import br.com.depaula.fullstack_backend.model.User;
import br.com.depaula.fullstack_backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("users")
public class UserController {

    private final UserService service;

    @Autowired
    public UserController(UserService service) {
        this.service = service;
    }

    // CREATE

    @PostMapping
    public User addUser(@RequestBody User user) {
        return service.addUser(user);
    }

    // READ

    @GetMapping("/{id}")
    public User findUserById(@PathVariable Long id) {
        return service.findUserById(id);
    }

    @GetMapping
    public Iterable<User> findAllUsers() {
        return service.findAllUsers();
    }

    // UPDATE

    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user) {
        return service.updateUser(id, user);
    }

    // DELETE

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        return service.deleteUser(id);
    }
}