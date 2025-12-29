package soft.mangalib.mappers;

import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import soft.mangalib.dto.GenreResponseDTO;
import soft.mangalib.entities.Genre;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-29T06:23:47+0500",
    comments = "version: 1.6.2, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.5.jar, environment: Java 21.0.9 (Microsoft)"
)
@Component
public class GenreMapperImpl implements GenreMapper {

    @Override
    public GenreResponseDTO toDto(Genre genre) {
        if ( genre == null ) {
            return null;
        }

        GenreResponseDTO genreResponseDTO = new GenreResponseDTO();

        genreResponseDTO.setId( genre.getId() );
        genreResponseDTO.setName( genre.getName() );

        return genreResponseDTO;
    }
}
