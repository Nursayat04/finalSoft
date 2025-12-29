package soft.mangalib.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import soft.mangalib.entities.Comment;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByChapterIdOrderByCreatedAtDesc(Long chapterId);
}
