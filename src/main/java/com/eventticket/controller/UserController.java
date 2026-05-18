package com.eventticket.controller;
import com.eventticket.model.User;
import com.eventticket.service.UserService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")

public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping

    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @DeleteMapping("/{id}")

    public boolean deleteUser(@PathVariable String id) {
        return userService.deleteUser(id);
    }

    @PostMapping("/register")

    public User register(@RequestBody User user) {
        return userService.register(user);
    }

    @PostMapping("/login")

    public User login(@RequestBody User user) {
        return userService.login(user.getEmail(), user.getPassword());
    }

    @GetMapping("/{id}")

    public User getUser(@PathVariable String id) {
        return userService.getUserById(id);
    }

    @PutMapping("/{id}")

    public User updateUser(@PathVariable String id, @RequestBody User user) {
        user.setUserID(id);
        return userService.updateUser(user);
    }

    @PostMapping("/reset-password")

    public boolean resetPassword(@RequestBody java.util.Map<String, String> payload) {
        return userService.resetPassword(payload.get("email"), payload.get("newPassword"));
    }
}
