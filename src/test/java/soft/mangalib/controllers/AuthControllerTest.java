package soft.mangalib.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import soft.mangalib.dto.UserRequestDTO;
import soft.mangalib.dto.UserResponseDTO;
import soft.mangalib.services.UserService;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;


import java.util.Set;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AuthController.class)
@AutoConfigureMockMvc(addFilters = false)
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void register_shouldReturnUserResponse() throws Exception {
        UserRequestDTO req = new UserRequestDTO();
        req.setUsername("test");
        req.setEmail("test@mail.com");
        req.setPassword("123456");

        UserResponseDTO resp = new UserResponseDTO();
        resp.setId(1L);
        resp.setUsername("test");
        resp.setEmail("test@mail.com");
        resp.setBlocked(false);
        resp.setRoles(Set.of("ROLE_USER"));

        when(userService.register(any(UserRequestDTO.class))).thenReturn(resp);

        mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.username").value("test"))
                .andExpect(jsonPath("$.email").value("test@mail.com"));

        verify(userService).register(any(UserRequestDTO.class));
    }
}