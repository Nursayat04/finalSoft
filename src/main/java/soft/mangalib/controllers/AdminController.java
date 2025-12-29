package soft.mangalib.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import soft.mangalib.dto.UserRequestDTO;
import soft.mangalib.dto.UserResponseDTO;
import soft.mangalib.services.UserService;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
@PreAuthorize("hasAuthority('ROLE_ADMIN')")
public class AdminController {

    private final UserService userService;

    @PostMapping("/users")
    public UserResponseDTO createUser(@Valid @RequestBody UserRequestDTO dto) {
        return userService.register(dto);
    }

    @PutMapping("/users/{id}/block")
    public void block(@PathVariable Long id, @RequestParam boolean blocked) {
        userService.blockUser(id, blocked);
    }

    @PutMapping("/users/{id}/role")
    public void setRole(@PathVariable Long id, @RequestParam String roleName) {
        userService.setRole(id, roleName);
    }

    @DeleteMapping("/users/{id}")
    public void delete(@PathVariable Long id) {
        userService.deleteUser(id);
    }
}
