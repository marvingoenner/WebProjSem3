package edu.fra.uas.user_service.repository;

import org.springframework.stereotype.Repository;
import edu.fra.uas.user_service.model.User;

import java.util.stream.Collectors;

import java.util.HashMap;
import java.util.List;

@Repository
public class UserRepository {
    private final HashMap<Long, User> users = new HashMap<>();
    private long currentId = 1;

public List<User> findAll() {
    return users.values().stream()
            .map(user -> new User(user.getId(), user.getUsername(), null, user.getRecipes()))
            .collect(Collectors.toList());
}

    public User findById(Long id) {
        return users.get(id);
    }

    public User findByUsername(String username) {
        return users.values().stream()
                .filter(user -> user.getUsername().equals(username))
                .findFirst()
                .orElse(null);
    }

    public User save(User user) {
        if (user.getId() == null) {
            user.setId(currentId++);
        }
        users.put(user.getId(), user);
        return user;
    }

    public User update(Long id, User updatedUser) {
        users.put(id, updatedUser);
        return updatedUser;
    }

    public void delete(Long id) {
        users.remove(id);
    }
}