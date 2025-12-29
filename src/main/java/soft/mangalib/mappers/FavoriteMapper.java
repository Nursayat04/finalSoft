package soft.mangalib.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import soft.mangalib.dto.FavoriteResponseDTO;
import soft.mangalib.entities.Favorite;

@Mapper(componentModel = "spring")
public interface FavoriteMapper {
    @Mapping(target="mangaId", source="manga.id")
    @Mapping(target="mangaTitle", source="manga.title")
    FavoriteResponseDTO toDto(Favorite favorite);
}
