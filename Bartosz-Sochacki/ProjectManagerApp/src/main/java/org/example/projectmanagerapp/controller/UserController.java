package org.example.projectmanagerapp.controller;

import org.example.projectmanagerapp.entity.User;
import org.example.projectmanagerapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;

@RestController
@RequestMapping("/api/users")
@Tag(name = "user-controller", description = "API do zarządzania użytkownikami")
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    @Operation(summary = "Pobierz wszystkich użytkowników", description = "Zwraca listę wszystkich użytkowników w systemie")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @PostMapping
    @Operation(summary = "Utwórz nowego użytkownika", description = "Tworzy nowego użytkownika w systemie")
    public User createUser(
            @Parameter(description = "Dane nowego użytkownika", required = true)
            @RequestBody User user) {
        return userService.createUser(user);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Aktualizuj użytkownika", description = "Aktualizuje istniejącego użytkownika na podstawie ID")
    public User updateUser(
            @Parameter(description = "ID użytkownika do aktualizacji", required = true)
            @PathVariable Long id,
            @Parameter(description = "Zaktualizowane dane użytkownika", required = true)
            @RequestBody User userDetails) {
        return userService.updateUser(id, userDetails);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Usuń użytkownika", description = "Usuwa użytkownika na podstawie ID")
    public void deleteUser(
            @Parameter(description = "ID użytkownika do usunięcia", required = true)
            @PathVariable Long id) {
        userService.deleteUser(id);
    }
    @GetMapping("/{id}")
    @Operation(summary = "Pobierz użytkownika po ID", description = "Zwraca użytkownika o podanym ID")
    public User getUserById(
            @Parameter(description = "ID użytkownika do pobrania", required = true)
            @PathVariable Long id) {
        return userService.getUserById(id);
    }
}