package soft.mangalib.mappers;

import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import soft.mangalib.dto.ChapterResponseDTO;
import soft.mangalib.entities.Chapter;
import soft.mangalib.entities.Manga;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-29T06:23:45+0500",
    comments = "version: 1.6.2, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.5.jar, environment: Java 21.0.9 (Microsoft)"
)
@Component
public class ChapterMapperImpl implements ChapterMapper {

    @Override
    public ChapterResponseDTO toDto(Chapter chapter) {
        if ( chapter == null ) {
            return null;
        }

        ChapterResponseDTO chapterResponseDTO = new ChapterResponseDTO();

        chapterResponseDTO.setMangaId( chapterMangaId( chapter ) );
        chapterResponseDTO.setId( chapter.getId() );
        chapterResponseDTO.setNumber( chapter.getNumber() );
        chapterResponseDTO.setTitle( chapter.getTitle() );
        chapterResponseDTO.setPublishedAt( chapter.getPublishedAt() );

        return chapterResponseDTO;
    }

    private Long chapterMangaId(Chapter chapter) {
        Manga manga = chapter.getManga();
        if ( manga == null ) {
            return null;
        }
        return manga.getId();
    }
}
