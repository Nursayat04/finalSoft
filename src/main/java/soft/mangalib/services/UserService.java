package soft.mangalib.services;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import soft.mangalib.dto.UserRequestDTO;
import soft.mangalib.dto.UserResponseDTO;
import soft.mangalib.entities.Role;
import soft.mangalib.entities.User;
import soft.mangalib.exceptions.BadRequestException;
import soft.mangalib.exceptions.NotFoundException;
import soft.mangalib.repositories.RoleRepository;
import soft.mangalib.repositories.UserRepository;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserResponseDTO register(UserRequestDTO dto) {
        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new BadRequestException("Username already exists");
        }
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new BadRequestException("Email already exists");
        }
        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseThrow(() -> new NotFoundException("ROLE_USER not found"));

        User u = User.builder()
                .username(dto.getUsername())
                .password(passwordEncoder.encode(dto.getPassword()))
                .email(dto.getEmail())
                .blocked(false)
                .build();
        u.getRoles().add(userRole);
        return toDto(userRepository.save(u));
    }

    public List<UserResponseDTO> getAll() {
        return userRepository.findAll().stream().map(this::toDto).toList();
    }

    public UserResponseDTO getById(Long id) {
        return toDto(userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found")));
    }

    public boolean changePassword(Long id, String oldPass, String newPass) {
        User user = userRepository.findById(id).orElseThrow(() -> new NotFoundException("User not found"));
        if (!passwordEncoder.matches(oldPass, user.getPassword())) return false;
        user.setPassword(passwordEncoder.encode(newPass));
        userRepository.save(user);
        return true;
    }

    public void blockUser(Long id, boolean blocked) {
        User user = userRepository.findById(id).orElseThrow(() -> new NotFoundException("User not found"));
        user.setBlocked(blocked);
        userRepository.save(user);
    }

    public void setRole(Long userId, String roleName) {
        User user = userRepository.findById(userId).orElseThrow(() -> new NotFoundException("User not found"));
        Role role = roleRepository.findByName(roleName).orElseThrow(() -> new NotFoundException("Role not found"));
        user.getRoles().clear();
        user.getRoles().add(role);
        userRepository.save(user);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    private UserResponseDTO toDto(User user) {
        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setBlocked(user.isBlocked());
        Set<String> roles = user.getRoles().stream().map(Role::getName).collect(Collectors.toSet());
        dto.setRoles(roles);
        return dto;
    }
}
