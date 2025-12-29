package soft.mangalib.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import soft.mangalib.dto.FavoriteResponseDTO;
import soft.mangalib.entities.Favorite;
import soft.mangalib.entities.Manga;
import soft.mangalib.entities.User;
import soft.mangalib.exceptions.BadRequestException;
import soft.mangalib.exceptions.NotFoundException;
import soft.mangalib.mappers.FavoriteMapper;
import soft.mangalib.repositories.FavoriteRepository;
import soft.mangalib.repositories.MangaRepository;
import soft.mangalib.repositories.UserRepository;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FavoriteService {

    private final FavoriteRepository favoriteRepository;
    private final UserRepository userRepository;
    private final MangaRepository mangaRepository;
    private final FavoriteMapper favoriteMapper;

    public void add(Long mangaId, Principal principal) {
        User user = userRepository.findByUsername(principal.getName())
                .orElseThrow(() -> new NotFoundException("User not found"));
        if (user.isBlocked()) throw new BadRequestException("User is blocked");

        Manga manga = mangaRepository.findById(mangaId).orElseThrow(() -> new NotFoundException("Manga not found"));

        if (favoriteRepository.findByUserIdAndMangaId(user.getId(), mangaId).isPresent()) {
            throw new BadRequestException("Already in favorites");
        }

        Favorite f = Favorite.builder()
                .user(user)
                .manga(manga)
                .createdAt(LocalDateTime.now())
                .build();
        favoriteRepository.save(f);
    }

    public void remove(Long mangaId, Principal principal) {
        User user = userRepository.findByUsername(principal.getName())
                .orElseThrow(() -> new NotFoundException("User not found"));

        Favorite f = favoriteRepository.findByUserIdAndMangaId(user.getId(), mangaId)
                .orElseThrow(() -> new NotFoundException("Favorite not found"));
        favoriteRepository.delete(f);
    }

    public List<FavoriteResponseDTO> myFavorites(Principal principal) {
        User user = userRepository.findByUsername(principal.getName())
                .orElseThrow(() -> new NotFoundException("User not found"));
        return favoriteRepository.findByUserIdOrderByCreatedAtDesc(user.getId()).stream()
                .map(favoriteMapper::toDto).toList();
    }
}
