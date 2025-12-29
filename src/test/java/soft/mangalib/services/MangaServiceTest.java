package soft.mangalib.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soft.mangalib.dto.GenreResponseDTO;
import soft.mangalib.dto.MangaRequestDTO;
import soft.mangalib.dto.MangaResponseDTO;
import soft.mangalib.entities.Genre;
import soft.mangalib.entities.Manga;
import soft.mangalib.mappers.GenreMapper;
import soft.mangalib.repositories.GenreRepository;
import soft.mangalib.repositories.MangaRepository;
import soft.mangalib.repositories.RatingRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MangaServiceTest {

    @Mock
    private MangaRepository mangaRepository;

    @Mock
    private GenreRepository genreRepository;

    @Mock
    private GenreMapper genreMapper;

    @Mock
    private RatingRepository ratingRepository;

    @InjectMocks
    private MangaService mangaService;

    private Genre g1;
    private Genre g2;

    @BeforeEach
    void init() {
        g1 = Genre.builder().id(1L).name("Action").build();
        g2 = Genre.builder().id(2L).name("Fantasy").build();
    }

    @Test
    void create_shouldSaveMangaWithGenres() {
        MangaRequestDTO request = new MangaRequestDTO();
        request.setTitle("One Piece");
        request.setDescription("Pirate story");
        request.setStatus("ONGOING");
        request.setGenreIds(List.of(1L, 2L));

        when(genreRepository.findAllById(List.of(1L, 2L))).thenReturn(List.of(g1, g2));

        when(mangaRepository.save(any(Manga.class))).thenAnswer(invocation -> {
            Manga saved = invocation.getArgument(0);
            saved.setId(100L);
            return saved;
        });

        when(ratingRepository.avgByManga(100L)).thenReturn(0.0);
        when(ratingRepository.countByManga(100L)).thenReturn(0L);

        // GenreMapper в проекте использует DTO с setters, поэтому делаем так:
        GenreResponseDTO dto1 = new GenreResponseDTO();
        dto1.setId(1L);
        dto1.setName("Action");

        GenreResponseDTO dto2 = new GenreResponseDTO();
        dto2.setId(2L);
        dto2.setName("Fantasy");

        when(genreMapper.toDto(g1)).thenReturn(dto1);
        when(genreMapper.toDto(g2)).thenReturn(dto2);

        MangaResponseDTO result = mangaService.create(request);

        ArgumentCaptor<Manga> captor = ArgumentCaptor.forClass(Manga.class);
        verify(mangaRepository).save(captor.capture());

        Manga savedEntity = captor.getValue();

        assertEquals("One Piece", savedEntity.getTitle());
        assertEquals("Pirate story", savedEntity.getDescription());
        assertEquals("ONGOING", savedEntity.getStatus());
        assertNotNull(savedEntity.getCreatedAt());
        assertEquals(2, savedEntity.getGenres().size());

        assertEquals(100L, result.getId());
        assertEquals("One Piece", result.getTitle());
        assertEquals(2, result.getGenres().size());
    }

    @Test
    void update_shouldUpdateFieldsAndGenres() {
        Manga existing = Manga.builder()
                .id(50L)
                .title("Old title")
                .description("Old desc")
                .status("ONGOING")
                .createdAt(LocalDateTime.now())
                .genres(List.of(g1))
                .build();

        MangaRequestDTO request = new MangaRequestDTO();
        request.setTitle("New title");
        request.setDescription("New desc");
        request.setStatus("COMPLETED");
        request.setGenreIds(List.of(2L));

        when(mangaRepository.findById(50L)).thenReturn(Optional.of(existing));
        when(genreRepository.findAllById(List.of(2L))).thenReturn(List.of(g2));
        when(mangaRepository.save(any(Manga.class))).thenAnswer(invocation -> invocation.getArgument(0));

        when(ratingRepository.avgByManga(50L)).thenReturn(3.2);
        when(ratingRepository.countByManga(50L)).thenReturn(7L);

        GenreResponseDTO dto2 = new GenreResponseDTO();
        dto2.setId(2L);
        dto2.setName("Fantasy");

        when(genreMapper.toDto(g2)).thenReturn(dto2);

        MangaResponseDTO result = mangaService.update(50L, request);

        assertEquals("New title", result.getTitle());
        assertEquals("New desc", result.getDescription());
        assertEquals("COMPLETED", result.getStatus());

        assertEquals(1, result.getGenres().size());
        assertEquals(2L, result.getGenres().get(0).getId());

        verify(mangaRepository).save(existing);
    }
}
