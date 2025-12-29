package soft.mangalib.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class ChapterRequestDTO {
    @Positive
    private int number;
    @NotBlank
    private String title;
}
