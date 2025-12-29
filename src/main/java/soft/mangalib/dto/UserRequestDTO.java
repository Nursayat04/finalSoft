package soft.mangalib.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserRequestDTO {
    @NotBlank
    private String username;
    @NotBlank
    private String password;
    @Email @NotBlank
    private String email;
}
