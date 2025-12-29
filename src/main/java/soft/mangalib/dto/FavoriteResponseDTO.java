package soft.mangalib.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class FavoriteResponseDTO {
    private Long id;
    private Long mangaId;
    private String mangaTitle;
    private LocalDateTime createdAt;
}
