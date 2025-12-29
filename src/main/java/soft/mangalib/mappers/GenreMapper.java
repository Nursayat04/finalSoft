package soft.mangalib.mappers;

import org.mapstruct.Mapper;
import soft.mangalib.dto.GenreResponseDTO;
import soft.mangalib.entities.Genre;

@Mapper(componentModel = "spring")
public interface GenreMapper {
    GenreResponseDTO toDto(Genre genre);
}
