package soft.mangalib.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import soft.mangalib.dto.ChapterRequestDTO;
import soft.mangalib.dto.ChapterResponseDTO;
import soft.mangalib.services.ChapterService;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ChapterController {

    private final ChapterService chapterService;

    @GetMapping("/api/manga/{mangaId}/chapters")
    public List<ChapterResponseDTO> byManga(@PathVariable Long mangaId) {
        return chapterService.getByManga(mangaId);
    }

    @PostMapping("/api/manga/{mangaId}/chapters")
    @PreAuthorize("hasAnyAuthority('ROLE_EDITOR','ROLE_ADMIN')")
    public ChapterResponseDTO create(@PathVariable Long mangaId, @Valid @RequestBody ChapterRequestDTO dto) {
        return chapterService.create(mangaId, dto);
    }

    @PutMapping("/api/chapters/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_EDITOR','ROLE_ADMIN')")
    public ChapterResponseDTO update(@PathVariable Long id, @Valid @RequestBody ChapterRequestDTO dto) {
        return chapterService.update(id, dto);
    }

    @DeleteMapping("/api/chapters/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_EDITOR','ROLE_ADMIN')")
    public void delete(@PathVariable Long id) {
        chapterService.delete(id);
    }
}
