package soft.mangalib.mappers;

import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import soft.mangalib.dto.CommentResponseDTO;
import soft.mangalib.entities.Chapter;
import soft.mangalib.entities.Comment;
import soft.mangalib.entities.User;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-29T06:23:47+0500",
    comments = "version: 1.6.2, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.5.jar, environment: Java 21.0.9 (Microsoft)"
)
@Component
public class CommentMapperImpl implements CommentMapper {

    @Override
    public CommentResponseDTO toDto(Comment comment) {
        if ( comment == null ) {
            return null;
        }

        CommentResponseDTO commentResponseDTO = new CommentResponseDTO();

        commentResponseDTO.setChapterId( commentChapterId( comment ) );
        commentResponseDTO.setUserId( commentUserId( comment ) );
        commentResponseDTO.setUsername( commentUserUsername( comment ) );
        commentResponseDTO.setId( comment.getId() );
        commentResponseDTO.setText( comment.getText() );
        commentResponseDTO.setCreatedAt( comment.getCreatedAt() );

        return commentResponseDTO;
    }

    private Long commentChapterId(Comment comment) {
        Chapter chapter = comment.getChapter();
        if ( chapter == null ) {
            return null;
        }
        return chapter.getId();
    }

    private Long commentUserId(Comment comment) {
        User user = comment.getUser();
        if ( user == null ) {
            return null;
        }
        return user.getId();
    }

    private String commentUserUsername(Comment comment) {
        User user = comment.getUser();
        if ( user == null ) {
            return null;
        }
        return user.getUsername();
    }
}
