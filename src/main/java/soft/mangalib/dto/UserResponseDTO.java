package soft.mangalib.dto;

import lombok.Data;
import java.util.Set;

@Data
public class UserResponseDTO {
    private Long id;
    private String username;
    private String email;
    private boolean blocked;
    private Set<String> roles;
}
