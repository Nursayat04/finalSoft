package soft.mangalib.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import soft.mangalib.dto.ChapterResponseDTO;
import soft.mangalib.entities.Chapter;

@Mapper(componentModel = "spring")
public interface ChapterMapper {
    @Mapping(target="mangaId", source="manga.id")
    ChapterResponseDTO toDto(Chapter chapter);
}
