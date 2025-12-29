package soft.mangalib.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import soft.mangalib.dto.CommentRequestDTO;
import soft.mangalib.dto.CommentResponseDTO;
import soft.mangalib.services.CommentService;

import java.security.Principal;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @GetMapping("/api/chapters/{chapterId}/comments")
    public List<CommentResponseDTO> get(@PathVariable Long chapterId) {
        return commentService.getByChapter(chapterId);
    }

    @PostMapping("/api/chapters/{chapterId}/comments")
    @PreAuthorize("hasAuthority('ROLE_USER')")
    public CommentResponseDTO add(@PathVariable Long chapterId,
                                  @Valid @RequestBody CommentRequestDTO dto,
                                  Principal principal) {
        return commentService.addComment(chapterId, dto, principal);
    }


    @PutMapping("/api/comments/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_USER','ROLE_EDITOR','ROLE_ADMIN')")
    public CommentResponseDTO update(@PathVariable Long id,
                                     @Valid @RequestBody CommentRequestDTO dto,
                                     Principal principal) {
        return commentService.update(id, dto, principal);
    }

    @DeleteMapping("/api/comments/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_EDITOR','ROLE_ADMIN')")
    public void delete(@PathVariable Long id) {
        commentService.delete(id);
    }
}
