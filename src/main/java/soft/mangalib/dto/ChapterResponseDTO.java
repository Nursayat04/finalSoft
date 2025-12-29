package soft.mangalib.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ChapterResponseDTO {
    private Long id;
    private Long mangaId;
    private int number;
    private String title;
    private LocalDateTime publishedAt;
}
