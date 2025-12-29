package soft.mangalib.mappers;

import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import soft.mangalib.dto.FavoriteResponseDTO;
import soft.mangalib.entities.Favorite;
import soft.mangalib.entities.Manga;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-29T06:23:46+0500",
    comments = "version: 1.6.2, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.5.jar, environment: Java 21.0.9 (Microsoft)"
)
@Component
public class FavoriteMapperImpl implements FavoriteMapper {

    @Override
    public FavoriteResponseDTO toDto(Favorite favorite) {
        if ( favorite == null ) {
            return null;
        }

        FavoriteResponseDTO favoriteResponseDTO = new FavoriteResponseDTO();

        favoriteResponseDTO.setMangaId( favoriteMangaId( favorite ) );
        favoriteResponseDTO.setMangaTitle( favoriteMangaTitle( favorite ) );
        favoriteResponseDTO.setId( favorite.getId() );
        favoriteResponseDTO.setCreatedAt( favorite.getCreatedAt() );

        return favoriteResponseDTO;
    }

    private Long favoriteMangaId(Favorite favorite) {
        Manga manga = favorite.getManga();
        if ( manga == null ) {
            return null;
        }
        return manga.getId();
    }

    private String favoriteMangaTitle(Favorite favorite) {
        Manga manga = favorite.getManga();
        if ( manga == null ) {
            return null;
        }
        return manga.getTitle();
    }
}
