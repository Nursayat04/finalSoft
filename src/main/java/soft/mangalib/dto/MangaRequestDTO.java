package soft.mangalib.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

@Data
public class MangaRequestDTO {
    @NotBlank
    private String title;
    private String description;
    @NotBlank
    private String status;
    private List<Long> genreIds;
}
