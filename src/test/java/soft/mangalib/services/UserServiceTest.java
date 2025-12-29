package soft.mangalib.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.server.ResponseStatusException;
import soft.mangalib.dto.UserRequestDTO;
import soft.mangalib.dto.UserResponseDTO;
import soft.mangalib.entities.Role;
import soft.mangalib.entities.User;
import soft.mangalib.repositories.RoleRepository;
import soft.mangalib.repositories.UserRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private RoleRepository roleRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    @Test
    void register_shouldCreateUserWithRoleUser() {
        UserRequestDTO req = new UserRequestDTO();
        req.setUsername("test");
        req.setEmail("test@mail.com");
        req.setPassword("123");

        when(userRepository.existsByUsername("test")).thenReturn(false);
        when(userRepository.existsByEmail("test@mail.com")).thenReturn(false);

        Role roleUser = Role.builder().id(1L).name("ROLE_USER").build();
        when(roleRepository.findByName("ROLE_USER")).thenReturn(Optional.of(roleUser));

        when(passwordEncoder.encode("123")).thenReturn("ENC");

        when(userRepository.save(any(User.class))).thenAnswer(inv -> {
            User u = inv.getArgument(0);
            u.setId(10L);
            return u;
        });

        UserResponseDTO result = userService.register(req);

        assertNotNull(result);
        assertEquals(10L, result.getId());
        assertEquals("test", result.getUsername());
        assertEquals("test@mail.com", result.getEmail());
        assertFalse(result.isBlocked());
        assertTrue(result.getRoles().contains("ROLE_USER"));

        verify(userRepository).save(any(User.class));
    }

    @Test
    void register_shouldThrowIfUsernameExists() {
        UserRequestDTO req = new UserRequestDTO();
        req.setUsername("test");
        req.setEmail("test@mail.com");
        req.setPassword("123");

        when(userRepository.existsByUsername("test")).thenReturn(true);

        ResponseStatusException ex = assertThrows(ResponseStatusException.class, () -> userService.register(req));
        assertEquals(HttpStatus.BAD_REQUEST, ex.getStatusCode());
        verify(userRepository, never()).save(any());
    }

    @Test
    void changePassword_shouldReturnFalseIfOldPasswordWrong() {
        User user = User.builder().id(1L).username("u").password("ENCOLD").email("e").blocked(false).build();
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("wrong", "ENCOLD")).thenReturn(false);

        boolean ok = userService.changePassword(1L, "wrong", "new");
        assertFalse(ok);

        verify(userRepository, never()).save(any());
    }

    @Test
    void setRole_shouldReplaceUserRoles() {
        User user = User.builder().id(2L).username("u").password("p").email("e").blocked(false).build();
        user.getRoles().add(Role.builder().id(1L).name("ROLE_USER").build());

        when(userRepository.findById(2L)).thenReturn(Optional.of(user));
        Role admin = Role.builder().id(3L).name("ROLE_ADMIN").build();
        when(roleRepository.findByName("ROLE_ADMIN")).thenReturn(Optional.of(admin));

        userService.setRole(2L, "ROLE_ADMIN");

        assertEquals(1, user.getRoles().size());
        assertTrue(user.getRoles().stream().anyMatch(r -> r.getName().equals("ROLE_ADMIN")));
        verify(userRepository).save(user);
    }
}