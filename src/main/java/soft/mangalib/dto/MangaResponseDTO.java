package soft.mangalib.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class MangaResponseDTO {
    private Long id;
    private String title;
    private String description;
    private String status;
    private LocalDateTime createdAt;
    private List<GenreResponseDTO> genres;

    private double avgRating;
    private long ratingCount;
}
