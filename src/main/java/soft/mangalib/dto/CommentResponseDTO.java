package soft.mangalib.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CommentResponseDTO {
    private Long id;
    private Long chapterId;
    private Long userId;
    private String username;
    private String text;
    private LocalDateTime createdAt;
}
