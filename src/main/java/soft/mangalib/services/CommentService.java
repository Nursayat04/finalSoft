package soft.mangalib.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import soft.mangalib.dto.CommentRequestDTO;
import soft.mangalib.dto.CommentResponseDTO;
import soft.mangalib.entities.Chapter;
import soft.mangalib.entities.Comment;
import soft.mangalib.entities.User;
import soft.mangalib.exceptions.BadRequestException;
import soft.mangalib.exceptions.NotFoundException;
import soft.mangalib.mappers.CommentMapper;
import soft.mangalib.repositories.ChapterRepository;
import soft.mangalib.repositories.CommentRepository;
import soft.mangalib.repositories.UserRepository;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final UserRepository userRepository;
    private final ChapterRepository chapterRepository;
    private final CommentMapper commentMapper;

    public List<CommentResponseDTO> getByChapter(Long chapterId) {
        return commentRepository.findByChapterIdOrderByCreatedAtDesc(chapterId).stream()
                .map(commentMapper::toDto).toList();
    }

    public CommentResponseDTO addComment(Long chapterId, CommentRequestDTO dto, Principal principal) {
        User user = userRepository.findByUsername(principal.getName())
                .orElseThrow(() -> new NotFoundException("User not found"));
        if (user.isBlocked()) throw new BadRequestException("User is blocked");

        Chapter chapter = chapterRepository.findById(chapterId)
                .orElseThrow(() -> new NotFoundException("Chapter not found"));

        Comment c = Comment.builder()
                .user(user)
                .chapter(chapter)
                .text(dto.getText())
                .createdAt(LocalDateTime.now())
                .build();

        return commentMapper.toDto(commentRepository.save(c));
    }


    public CommentResponseDTO update(Long commentId, CommentRequestDTO dto, Principal principal) {
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new NotFoundException("Comment not found"));

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        boolean isAdminOrEditor = auth != null && auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN") || a.getAuthority().equals("ROLE_EDITOR"));

        if (!isAdminOrEditor && !comment.getUser().getUsername().equals(principal.getName())) {
            throw new BadRequestException("You can update only your own comments");
        }

        comment.setText(dto.getText());
        return commentMapper.toDto(commentRepository.save(comment));
    }

    public void delete(Long commentId) {
        commentRepository.deleteById(commentId);
    }
}
