package soft.mangalib.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import soft.mangalib.entities.Favorite;

import java.util.List;
import java.util.Optional;

public interface FavoriteRepository extends JpaRepository<Favorite, Long> {
    Optional<Favorite> findByUserIdAndMangaId(Long userId, Long mangaId);
    List<Favorite> findByUserIdOrderByCreatedAtDesc(Long userId);
}
