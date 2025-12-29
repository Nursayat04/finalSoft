package soft.mangalib.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import soft.mangalib.dto.GenreRequestDTO;
import soft.mangalib.dto.GenreResponseDTO;
import soft.mangalib.services.GenreService;

import java.util.List;

@RestController
@RequestMapping("/api/genres")
@RequiredArgsConstructor
public class GenreController {

    private final GenreService genreService;

    @GetMapping
    public List<GenreResponseDTO> getAll() {
        return genreService.getAll();
    }

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_EDITOR','ROLE_ADMIN')")
    public GenreResponseDTO create(@Valid @RequestBody GenreRequestDTO dto) {
        return genreService.create(dto);
    }


    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_EDITOR','ROLE_ADMIN')")
    public GenreResponseDTO update(@PathVariable Long id, @Valid @RequestBody GenreRequestDTO dto) {
        return genreService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public void delete(@PathVariable Long id) {
        genreService.delete(id);
    }
}
