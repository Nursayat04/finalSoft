package soft.mangalib.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import soft.mangalib.entities.Rating;

import java.util.Optional;

public interface RatingRepository extends JpaRepository<Rating, Long> {
    Optional<Rating> findByUserIdAndMangaId(Long userId, Long mangaId);

    @Query("select coalesce(avg(r.value),0) from Rating r where r.manga.id = :mangaId")
    double avgByManga(Long mangaId);

    @Query("select count(r) from Rating r where r.manga.id = :mangaId")
    long countByManga(Long mangaId);
}
