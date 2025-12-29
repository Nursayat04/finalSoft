package soft.mangalib.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import soft.mangalib.entities.Chapter;

import java.util.List;

public interface ChapterRepository extends JpaRepository<Chapter, Long> {
    List<Chapter> findByMangaIdOrderByNumberAsc(Long mangaId);
}
