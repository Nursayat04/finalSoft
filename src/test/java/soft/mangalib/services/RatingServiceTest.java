package soft.mangalib.services;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import soft.mangalib.dto.RatingRequestDTO;
import soft.mangalib.entities.Manga;
import soft.mangalib.entities.Rating;
import soft.mangalib.entities.User;
import soft.mangalib.repositories.MangaRepository;
import soft.mangalib.repositories.RatingRepository;
import soft.mangalib.repositories.UserRepository;

import java.security.Principal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RatingServiceTest {

    @Test
    void shouldCreateOrUpdateRating() {
        RatingRepository ratingRepository = mock(RatingRepository.class);
        UserRepository userRepository = mock(UserRepository.class);
        MangaRepository mangaRepository = mock(MangaRepository.class);

        RatingService service = new RatingService(ratingRepository, userRepository, mangaRepository);

        User user = User.builder().id(10L).username("u1").blocked(false).build();
        Manga manga = Manga.builder().id(5L).title("Bleach").build();

        when(userRepository.findByUsername("u1")).thenReturn(Optional.of(user));
        when(mangaRepository.findById(5L)).thenReturn(Optional.of(manga));
        when(ratingRepository.findByUserIdAndMangaId(10L, 5L)).thenReturn(Optional.empty());

        RatingRequestDTO dto = new RatingRequestDTO();
        dto.setValue(9);

        Principal principal = () -> "u1";

        service.rate(5L, dto, principal);

        ArgumentCaptor<Rating> captor = ArgumentCaptor.forClass(Rating.class);
        verify(ratingRepository).save(captor.capture());
        Rating saved = captor.getValue();

        assertEquals(9, saved.getValue());
        assertEquals(user, saved.getUser());
        assertEquals(manga, saved.getManga());
    }
}
