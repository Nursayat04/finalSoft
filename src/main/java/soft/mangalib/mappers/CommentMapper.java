package soft.mangalib.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import soft.mangalib.dto.CommentResponseDTO;
import soft.mangalib.entities.Comment;

@Mapper(componentModel = "spring")
public interface CommentMapper {
    @Mapping(target="chapterId", source="chapter.id")
    @Mapping(target="userId", source="user.id")
    @Mapping(target="username", source="user.username")
    CommentResponseDTO toDto(Comment comment);
}
