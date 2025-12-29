package soft.mangalib.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import soft.mangalib.dto.RatingRequestDTO;
import soft.mangalib.dto.RatingStatsDTO;
import soft.mangalib.services.RatingService;

import java.security.Principal;

@RestController
@RequiredArgsConstructor
public class RatingController {

    private final RatingService ratingService;

    @PostMapping("/api/manga/{mangaId}/rating")
    @PreAuthorize("hasAuthority('ROLE_USER')")
    public void rate(@PathVariable Long mangaId, @Valid @RequestBody RatingRequestDTO dto, Principal principal) {
        ratingService.rate(mangaId, dto, principal);
    }

    @GetMapping("/api/manga/{mangaId}/rating-stats")
    public RatingStatsDTO stats(@PathVariable Long mangaId) {
        return ratingService.stats(mangaId);
    }
}
