package auca.ac.rw.question6_userprofile_api.controller;

import auca.ac.rw.question6_userprofile_api.model.UserProfile;
import auca.ac.rw.question6_userprofile_api.model.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserProfileController {
    
    private List<UserProfile> users = new ArrayList<>();
    private Long nextId = 1L;

    // Initialize with sample data
    public UserProfileController() {
        users.add(new UserProfile(nextId++, "johndoe", "john@example.com", "John Doe", "Software Developer", "https://example.com/pic1.jpg", true));
        users.add(new UserProfile(nextId++, "janesmith", "jane@example.com", "Jane Smith", "UI/UX Designer", "https://example.com/pic2.jpg", true));
        users.add(new UserProfile(nextId++, "mikebrown", "mike@example.com", "Mike Brown", "Data Scientist", "https://example.com/pic3.jpg", false));
    }

    // GET all users
    @GetMapping
    public ApiResponse getAllUsers() {
        return new ApiResponse(true, "Users retrieved successfully", users);
    }

    // GET user by ID
    @GetMapping("/{id}")
    public ApiResponse getUserById(@PathVariable Long id) {
        UserProfile user = users.stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .orElse(null);
        
        if (user != null) {
            return new ApiResponse(true, "User found", user);
        } else {
            return new ApiResponse(false, "User not found", null);
        }
    }

    // POST - Create new user
    @PostMapping
    public ApiResponse createUser(@RequestBody UserProfile user) {
        user.setId(nextId++);
        users.add(user);
        return new ApiResponse(true, "User created successfully", user);
    }

    // PUT - Update user
    @PutMapping("/{id}")
    public ApiResponse updateUser(@PathVariable Long id, @RequestBody UserProfile updatedUser) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId().equals(id)) {
                updatedUser.setId(id);
                users.set(i, updatedUser);
                return new ApiResponse(true, "User updated successfully", updatedUser);
            }
        }
        return new ApiResponse(false, "User not found", null);
    }

    // DELETE user
    @DeleteMapping("/{id}")
    public ApiResponse deleteUser(@PathVariable Long id) {
        boolean removed = users.removeIf(user -> user.getId().equals(id));
        if (removed) {
            return new ApiResponse(true, "User deleted successfully", null);
        } else {
            return new ApiResponse(false, "User not found", null);
        }
    }

    // GET active users
    @GetMapping("/active")
    public ApiResponse getActiveUsers() {
        List<UserProfile> activeUsers = users.stream()
                .filter(UserProfile::isActive)
                .toList();
        return new ApiResponse(true, "Active users retrieved", activeUsers);
    }

    // GET user by username
    @GetMapping("/username/{username}")
    public ApiResponse getUserByUsername(@PathVariable String username) {
        UserProfile user = users.stream()
                .filter(u -> u.getUsername().equalsIgnoreCase(username))
                .findFirst()
                .orElse(null);
        
        if (user != null) {
            return new ApiResponse(true, "User found", user);
        } else {
            return new ApiResponse(false, "User not found", null);
        }
    }
}