package soft.mangalib.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RatingStatsDTO {
    private double avgRating;
    private long count;
}
