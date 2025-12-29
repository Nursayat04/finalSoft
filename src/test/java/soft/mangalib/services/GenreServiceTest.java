package soft.mangalib.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;
import soft.mangalib.dto.GenreRequestDTO;
import soft.mangalib.dto.GenreResponseDTO;
import soft.mangalib.entities.Genre;
import soft.mangalib.mappers.GenreMapper;
import soft.mangalib.repositories.GenreRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GenreServiceTest {

    @Mock
    private GenreRepository genreRepository;

    @Mock
    private GenreMapper genreMapper;

    @InjectMocks
    private GenreService genreService;

    @Test
    void getAll_shouldReturnMappedDtos() {
        Genre g1 = Genre.builder().id(1L).name("Action").build();
        Genre g2 = Genre.builder().id(2L).name("Drama").build();

        when(genreRepository.findAll()).thenReturn(List.of(g1, g2));

        GenreResponseDTO d1 = new GenreResponseDTO(); d1.setId(1L); d1.setName("Action");
        GenreResponseDTO d2 = new GenreResponseDTO(); d2.setId(2L); d2.setName("Drama");

        when(genreMapper.toDto(g1)).thenReturn(d1);
        when(genreMapper.toDto(g2)).thenReturn(d2);

        List<GenreResponseDTO> result = genreService.getAll();

        assertEquals(2, result.size());
        assertEquals("Action", result.get(0).getName());
        assertEquals("Drama", result.get(1).getName());
        verify(genreRepository).findAll();
    }

    @Test
    void create_shouldThrowIfDuplicate() {
        GenreRequestDTO req = new GenreRequestDTO();
        req.setName("Action");

        when(genreRepository.existsByNameIgnoreCase("Action")).thenReturn(true);

        assertThrows(ResponseStatusException.class, () -> genreService.create(req));
        verify(genreRepository, never()).save(any());
    }

    @Test
    void update_shouldChangeName() {
        Genre existing = Genre.builder().id(10L).name("Old").build();
        when(genreRepository.findById(10L)).thenReturn(Optional.of(existing));
        when(genreRepository.existsByNameIgnoreCase("New")).thenReturn(false);

        GenreRequestDTO req = new GenreRequestDTO();
        req.setName("New");

        when(genreRepository.save(any(Genre.class))).thenAnswer(inv -> inv.getArgument(0));

        GenreResponseDTO dto = new GenreResponseDTO();
        dto.setId(10L); dto.setName("New");
        when(genreMapper.toDto(any(Genre.class))).thenReturn(dto);

        GenreResponseDTO result = genreService.update(10L, req);

        assertEquals(10L, result.getId());
        assertEquals("New", result.getName());
        verify(genreRepository).save(existing);
    }

    @Test
    void delete_shouldThrowIfNotFound() {
        when(genreRepository.existsById(99L)).thenReturn(false);
        assertThrows(ResponseStatusException.class, () -> genreService.delete(99L));
        verify(genreRepository, never()).deleteById(anyLong());
    }
}