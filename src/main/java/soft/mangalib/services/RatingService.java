package soft.mangalib.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import soft.mangalib.dto.RatingRequestDTO;
import soft.mangalib.dto.RatingStatsDTO;
import soft.mangalib.entities.Manga;
import soft.mangalib.entities.Rating;
import soft.mangalib.entities.User;
import soft.mangalib.exceptions.BadRequestException;
import soft.mangalib.exceptions.NotFoundException;
import soft.mangalib.repositories.MangaRepository;
import soft.mangalib.repositories.RatingRepository;
import soft.mangalib.repositories.UserRepository;

import java.security.Principal;

@Service
@RequiredArgsConstructor
public class RatingService {

    private final RatingRepository ratingRepository;
    private final UserRepository userRepository;
    private final MangaRepository mangaRepository;

    public void rate(Long mangaId, RatingRequestDTO dto, Principal principal) {
        User user = userRepository.findByUsername(principal.getName())
                .orElseThrow(() -> new NotFoundException("User not found"));
        if (user.isBlocked()) throw new BadRequestException("User is blocked");

        Manga manga = mangaRepository.findById(mangaId).orElseThrow(() -> new NotFoundException("Manga not found"));

        Rating rating = ratingRepository.findByUserIdAndMangaId(user.getId(), mangaId)
                .orElse(Rating.builder().user(user).manga(manga).build());

        rating.setValue(dto.getValue());
        ratingRepository.save(rating);
    }

    public RatingStatsDTO stats(Long mangaId) {
        return new RatingStatsDTO(ratingRepository.avgByManga(mangaId), ratingRepository.countByManga(mangaId));
    }
}
