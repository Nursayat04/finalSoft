package soft.mangalib.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import soft.mangalib.dto.MangaRequestDTO;
import soft.mangalib.dto.MangaResponseDTO;
import soft.mangalib.dto.RatingStatsDTO;
import soft.mangalib.services.MangaService;

import java.util.List;

@RestController
@RequestMapping("/api/manga")
@RequiredArgsConstructor
public class MangaController {

    private final MangaService mangaService;

    @GetMapping
    public List<MangaResponseDTO> search(@RequestParam(required = false) String query,
                                        @RequestParam(required = false) Long genreId) {
        return mangaService.search(query, genreId);
    }

    @GetMapping("/{id}")
    public MangaResponseDTO getById(@PathVariable Long id) {
        return mangaService.getById(id);
    }

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_EDITOR','ROLE_ADMIN')")
    public MangaResponseDTO create(@Valid @RequestBody MangaRequestDTO dto) {
        return mangaService.create(dto);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_EDITOR','ROLE_ADMIN')")
    public MangaResponseDTO update(@PathVariable Long id, @Valid @RequestBody MangaRequestDTO dto) {
        return mangaService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public void delete(@PathVariable Long id) {
        mangaService.delete(id);
    }

    @GetMapping("/{id}/rating")
    public RatingStatsDTO rating(@PathVariable Long id) {
        return mangaService.ratingStats(id);
    }
}
