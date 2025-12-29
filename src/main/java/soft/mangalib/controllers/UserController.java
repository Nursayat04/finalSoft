package soft.mangalib.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import soft.mangalib.dto.UserResponseDTO;
import soft.mangalib.services.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public List<UserResponseDTO> getAll() {
        return userService.getAll();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public UserResponseDTO getById(@PathVariable Long id) {
        return userService.getById(id);
    }

    @PutMapping("/{id}/change-password")
    @PreAuthorize("isAuthenticated()")
    public String changePassword(@PathVariable Long id,
                                 @RequestParam String oldPass,
                                 @RequestParam String newPass) {
        boolean success = userService.changePassword(id, oldPass, newPass);
        return success ? "Пароль успешно изменен" : "Ошибка: старый пароль неверный";
    }
}
