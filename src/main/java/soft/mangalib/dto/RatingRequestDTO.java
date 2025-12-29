package soft.mangalib.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;

@Data
public class RatingRequestDTO {
    @Min(1) @Max(10)
    private int value;
}
