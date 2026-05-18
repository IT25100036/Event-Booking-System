package com.eventticket.repository;
import com.eventticket.model.User;
import com.eventticket.model.Customer;
import com.eventticket.model.Admin;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository

public class UserRepository extends BaseRepository {
    private final String FILE_NAME = "users.txt";

    public List<User> findAll() {
        List<User> users = new ArrayList<>();
        for (String line : readLines(FILE_NAME)) {
            String[] parts = line.split("\\|");
            if (parts.length >= 7) {
                String id = parts[0];
                String name = parts[1];
                String email = parts[2];
                String password = parts[3];
                String phone = parts[4];
                String dob = parts[5];
                String address = parts[6];
                String profileImage = (parts.length >= 8) ? parts[7] : "";
                String role = (parts.length >= 9) ? parts[8] : "CUSTOMER";

                if (role.equals("ADMIN")) {
                    Admin a = new Admin(id, name, email, password, phone, dob, address, profileImage, role);
                    a.setRole("ADMIN");
                    users.add(a);
                } else {
                    Customer c = new Customer(id, name, email, password, phone, dob, address, profileImage);
                    c.setRole("CUSTOMER");
                    users.add(c);
                }
            }
        }
        return users;
    }

    public User findById(String id) {
        return findAll().stream().filter(u -> u.getUserID().equals(id)).findFirst().orElse(null);
    }

    public User findByEmail(String email) {
        if (email == null) return null;
        String searchEmail = email.trim();
        return findAll().stream()
                .filter(u -> u.getEmail() != null && u.getEmail().trim().equalsIgnoreCase(searchEmail))
                .findFirst()
                .orElse(null);
    }

    public void save(User user) {
        List<User> users = findAll();
        users.removeIf(u -> u.getUserID().equals(user.getUserID()));
        users.add(user);
        saveAll(users);
    }

    public void delete(String id) {
        List<User> users = findAll();
        users.removeIf(u -> u.getUserID().equals(id));
        saveAll(users);
    }

    private void saveAll(List<User> users) {
        List<String> lines = new ArrayList<>();
        for (User u : users) {
            if (u instanceof Admin) {
                Admin a = (Admin) u;
                lines.add(a.getUserID() + "|" + a.getName() + "|" + a.getEmail() + "|" + a.getPassword() + "|" + a.getPhoneNumber() + "|" + a.getDateOfBirth() + "|" + a.getAddress() + "|" + a.getProfileImage() + "|ADMIN");
            } else {
                lines.add(u.getUserID() + "|" + u.getName() + "|" + u.getEmail() + "|" + u.getPassword() + "|" + u.getPhoneNumber() + "|" + u.getDateOfBirth() + "|" + u.getAddress() + "|" + u.getProfileImage() + "|CUSTOMER");
            }
        }
        writeLines(FILE_NAME, lines);
    }
}
