package soft.mangalib.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import soft.mangalib.dto.FavoriteResponseDTO;
import soft.mangalib.services.FavoriteService;

import java.security.Principal;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class FavoriteController {

    private final FavoriteService favoriteService;

    @PostMapping("/api/manga/{mangaId}/favorite")
    @PreAuthorize("hasAuthority('ROLE_USER')")
    public void add(@PathVariable Long mangaId, Principal principal) {
        favoriteService.add(mangaId, principal);
    }

    @DeleteMapping("/api/manga/{mangaId}/favorite")
    @PreAuthorize("hasAuthority('ROLE_USER')")
    public void remove(@PathVariable Long mangaId, Principal principal) {
        favoriteService.remove(mangaId, principal);
    }

    @GetMapping("/api/users/me/favorites")
    @PreAuthorize("hasAuthority('ROLE_USER')")
    public List<FavoriteResponseDTO> myFavorites(Principal principal) {
        return favoriteService.myFavorites(principal);
    }
}
