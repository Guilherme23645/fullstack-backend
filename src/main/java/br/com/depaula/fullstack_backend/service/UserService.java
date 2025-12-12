package br.com.depaula.fullstack_backend.service;

import br.com.depaula.fullstack_backend.exception.UserNotFoundException;
import br.com.depaula.fullstack_backend.model.User;
import br.com.depaula.fullstack_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository repository;

    @Autowired
    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    // CREATE

    public User addUser(User user) {
        return repository.save(user);
    }

    // READ

    public User findUserById(Long id) {
        return repository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
    }

    public Iterable<User> findAllUsers() {
        return repository.findAll();
    }

    // UPDATE

    public User updateUser(Long id, User user) {
        return repository.findById(id)
                .map(storedUser -> {
                    storedUser.setUsername(user.getUsername());
                    storedUser.setName(user.getName());
                    storedUser.setEmail(user.getEmail());
                    return repository.save(user);
                }).orElseThrow(() -> new UserNotFoundException(id));
    }

    // DELETE

    public String deleteUser(Long id) {
        if (!repository.existsById(id)) throw new UserNotFoundException(id);
        repository.deleteById(id);
        return "User with id" + id + "has been deleted";
    }
}
