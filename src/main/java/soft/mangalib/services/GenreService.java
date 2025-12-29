package soft.mangalib.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import soft.mangalib.dto.GenreRequestDTO;
import soft.mangalib.dto.GenreResponseDTO;
import soft.mangalib.entities.Genre;
import soft.mangalib.exceptions.BadRequestException;
import soft.mangalib.exceptions.NotFoundException;
import soft.mangalib.mappers.GenreMapper;
import soft.mangalib.repositories.GenreRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GenreService {

    private final GenreRepository genreRepository;
    private final GenreMapper genreMapper;

    public List<GenreResponseDTO> getAll() {
        return genreRepository.findAll().stream().map(genreMapper::toDto).toList();
    }

    public GenreResponseDTO create(GenreRequestDTO dto) {
        if (genreRepository.existsByNameIgnoreCase(dto.getName())) {
            throw new BadRequestException("Genre already exists");
        }
        Genre g = Genre.builder().name(dto.getName()).build();
        return genreMapper.toDto(genreRepository.save(g));
    }


    public GenreResponseDTO update(Long id, GenreRequestDTO dto) {
        Genre genre = genreRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Genre not found"));

        // if name is unchanged -> ok, else check duplicates
        if (!genre.getName().equalsIgnoreCase(dto.getName())
                && genreRepository.existsByNameIgnoreCase(dto.getName())) {
            throw new BadRequestException("Genre already exists");
        }

        genre.setName(dto.getName());
        return genreMapper.toDto(genreRepository.save(genre));
    }

    public void delete(Long id) {
        if (!genreRepository.existsById(id)) throw new NotFoundException("Genre not found");
        genreRepository.deleteById(id);
    }
}
