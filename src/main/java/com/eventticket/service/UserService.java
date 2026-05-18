package com.eventticket.service;
import com.eventticket.model.User;
import com.eventticket.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service

public class UserService {
    private final UserRepository userRepository;
    private final NotificationService notificationService;

    public UserService(UserRepository userRepository, NotificationService notificationService) {
        this.userRepository = userRepository;
        this.notificationService = notificationService;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public boolean deleteUser(String id) {
        User user = userRepository.findById(id);
        if (user != null) {
            if ("ADMIN".equals(user.getRole())) {
                return false;
            }
            userRepository.delete(id);
            return true;
        }
        return false;
    }

    public User register(User user) {
        userRepository.save(user);
        notificationService.sendRegistrationNotification(user.getEmail());
        return user;
    }

    public User login(String email, String password) {
        User user = userRepository.findByEmail(email);
        if (user != null && user.getPassword().equals(password)) {
            notificationService.sendLoginNotification(user.getEmail());
            return user;
        }
        return null;
    }

    public User getUserById(String id) {
        return userRepository.findById(id);
    }

    public User updateUser(User user) {
        userRepository.save(user);
        return user;
    }

    public boolean resetPassword(String email, String newPassword) {
        User user = userRepository.findByEmail(email);
        if (user != null) {
            user.setPassword(newPassword);
            userRepository.save(user);
            return true;
        }
        return false;
    }
}
